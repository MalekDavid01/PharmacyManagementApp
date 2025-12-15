import { useState } from "react";
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from "@/components/ui/dialog";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select";
import { Textarea } from "@/components/ui/textarea";
import { useToast } from "@/hooks/use-toast";
import { prescriptionAPI, prescriberAPI, medicationAPI, patientAPI } from "@/lib/api";

interface CreatePrescriptionDialogProps {
  open: boolean;
  onOpenChange: (open: boolean) => void;
}

const allowedMethodsOfAdministration = [
  "ORAL",
  "NASAL",
  "SUPPOSITORY",
  "INTRAMUSCULAR_INJECTION",
  "INTRAVENOUS_INJECTION",
  "TOPICAL",
] as const;

type MethodOfAdministration = (typeof allowedMethodsOfAdministration)[number];

const allowedRefillTypes = [
  "REFILLABLE",
  "REFILLABLE_WITH_RE_AUTHORIZATION",
  "NON_REFILLABLE",
] as const;

type RefillType = (typeof allowedRefillTypes)[number];

export default function CreatePrescriptionDialog({ open, onOpenChange }: CreatePrescriptionDialogProps) {
  const { toast } = useToast();
  const [formData, setFormData] = useState({
    phin: "",
    prescriberId: "",
    prescriptionDate: "",
    din: "",
    drugName: "",
    drugStrength: "",
    drugQuantity: "",
    methodOfAdministration: "",
    frequencyOfAdministration: "",
    otherOptionalConsiderations: "",
    refillType: "REFILLABLE",
    refillCount: "",
  });

  const [prescriberValidation, setPrescriberValidation] = useState<boolean | null>(null);
  const [dinValidation, setDinValidation] = useState<boolean | null>(null);
  const [phinValidation, setPhinValidation] = useState<boolean | null>(null);

  const validateMethodOfAdministration = (value: string) => {
    return allowedMethodsOfAdministration.includes(value as MethodOfAdministration);
  };

  const validateRefillType = (value: string) => {
    return allowedRefillTypes.includes(value as RefillType);
  };

  const validatePrescriber = async (id: string) => {
    if (!id) {
      setPrescriberValidation(null);
      return;
    }
    try {
      const result = await prescriberAPI.validatePrescriber(id);
      setPrescriberValidation(result.valid);
    } catch (error) {
      setPrescriberValidation(false);
    }
  };

  const validateDIN = async (din: string) => {
    if (!din) {
      setDinValidation(null);
      return;
    }

    if (din.length !== 8 || !/^\d{8}$/.test(din)) {
      setDinValidation(false);
      toast({
        title: "Invalid DIN Format",
        description: "DIN must be exactly 8 numeric characters",
        variant: "destructive",
      });
      return;
    }

    try {
      const result = await medicationAPI.validateDIN(din);
      setDinValidation(result.valid);
      if (!result.valid) {
        toast({
          title: "Invalid DIN",
          description: "This medication does not exist in Health Canada's Drug Product Database",
          variant: "destructive",
        });
      }
    } catch (error) {
      setDinValidation(false);
      toast({
        title: "Validation Failed",
        description: "Unable to validate DIN",
        variant: "destructive",
      });
    }
  };

  const validatePHIN = async (phin: string) => {
    if (!phin) {
      setPhinValidation(null);
      return;
    }
    try {
      const result = await patientAPI.getPatientExists(phin);
      const patientExists = result;

      if (!patientExists) {
        setPhinValidation(false);
        toast({
          title: "Invalid PHIN",
          description: "This PHIN does not exist in the patient database.",
          variant: "destructive",
        });
        return;
      }

      setPhinValidation(true);
    } catch (error) {
      setPhinValidation(false);
      toast({
        title: "Validation Failed",
        description: "Unable to validate PHIN",
        variant: "destructive",
      });
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (prescriberValidation !== true) {
      toast({
        title: "Invalid Prescriber",
        description: "Please enter a valid prescriber ID",
        variant: "destructive",
      });
      return;
    }

    if (dinValidation !== true) {
      toast({
        title: "Invalid DIN",
        description: "Please enter a valid DIN from Health Canada's Drug Product Database",
        variant: "destructive",
      });
      return;
    }

    if (phinValidation !== true) {
      toast({
        title: "Invalid PHIN",
        description: "Please enter a valid PHIN from the database",
        variant: "destructive",
      });
      return;
    }

    if (!validateMethodOfAdministration(formData.methodOfAdministration)) {
      toast({
        title: "Invalid Method of Administration",
        description: "Please select a valid method from the dropdown.",
        variant: "destructive",
      });
      return;
    }

    if (!validateRefillType(formData.refillType)) {
      toast({
        title: "Invalid Refill Type",
        description: "Please select a valid refill type.",
        variant: "destructive",
      });
      return;
    }

    try {
      const prescriptionDate = new Date(formData.prescriptionDate).toISOString();

      await prescriptionAPI.createPrescription({
        patientPhin: parseInt(formData.phin),
        drugId: parseInt(formData.din),
        drugName: formData.drugName,
        drugStrength: formData.drugStrength,
        drugQuantity: formData.drugQuantity,
        methodOfAdministration: formData.methodOfAdministration,
        frequencyOfAdministration: formData.frequencyOfAdministration,
        otherOptionalConsiderations: formData.otherOptionalConsiderations,
        refillableType: formData.refillType,
        refillCount: formData.refillCount ? parseInt(formData.refillCount) : undefined,
        prescriptionStatus: "NEWLY_CREATED",
        prescriberLicenseNumber: parseInt(formData.prescriberId),
        prescriptionDate,
      });

      toast({
        title: "Prescription Created",
        description: "New prescription has been submitted successfully",
      });

      onOpenChange(false);
      setFormData({
        phin: "",
        prescriberId: "",
        prescriptionDate: "",
        din: "",
        drugName: "",
        drugStrength: "",
        drugQuantity: "",
        methodOfAdministration: "",
        frequencyOfAdministration: "",
        otherOptionalConsiderations: "",
        refillType: "REFILLABLE",
        refillCount: "",
      });
      setPrescriberValidation(null);
      setDinValidation(null);
      setPhinValidation(null);
    } catch (error: any) {
      toast({
        title: "Failed to Create Prescription",
        description: error.message || "Unable to connect to server",
        variant: "destructive",
      });
    }
  };

  return (
    <Dialog open={open} onOpenChange={onOpenChange}>
      <DialogContent className="max-w-2xl max-h-[90vh] overflow-y-auto">
        <DialogHeader>
          <DialogTitle>Create New Prescription</DialogTitle>
          <DialogDescription>Fill in the prescription details below</DialogDescription>
        </DialogHeader>
        <form onSubmit={handleSubmit} className="space-y-4">

          <div className="grid gap-4 md:grid-cols-2">

            <div className="space-y-2">
              <Label htmlFor="phin">PHIN *</Label>
              <Input
                id="phin"
                required
                value={formData.phin}
                onChange={(e) => {
                  setFormData({ ...formData, phin: e.target.value });
                  setPhinValidation(null);
                }}
                onBlur={(e) => validatePHIN(e.target.value)}
                className={
                  phinValidation === true
                    ? "border-green-500"
                    : phinValidation === false
                      ? "border-destructive"
                      : ""
                }
              />
              {phinValidation === true && <p className="text-sm text-green-600">Valid PHIN</p>}
              {phinValidation === false && <p className="text-sm text-destructive">PHIN not found</p>}
            </div>

            <div className="space-y-2">
              <Label htmlFor="prescriberId">Prescriber ID *</Label>
              <Input
                id="prescriberId"
                required
                value={formData.prescriberId}
                onChange={(e) => setFormData({ ...formData, prescriberId: e.target.value })}
                onBlur={(e) => validatePrescriber(e.target.value)}
                className={
                  prescriberValidation === true
                    ? "border-green-500"
                    : prescriberValidation === false
                      ? "border-destructive"
                      : ""
                }
              />
              {prescriberValidation === true && <p className="text-sm text-green-600">Valid Prescriber</p>}
              {prescriberValidation === false && <p className="text-sm text-destructive">Invalid Prescriber ID</p>}
            </div>
          </div>


          <div className="grid gap-4 md:grid-cols-2">
            <div className="space-y-2">
              <Label htmlFor="prescriptionDate">Prescription Date *</Label>
              <Input
                id="prescriptionDate"
                type="date"
                required
                value={formData.prescriptionDate}
                onChange={(e) => setFormData({ ...formData, prescriptionDate: e.target.value })}
              />
            </div>
          </div>


          <div className="grid gap-4 md:grid-cols-2">
            <div className="space-y-2">
              <Label htmlFor="din">DIN (Drug Identification Number) *</Label>
              <Input
                id="din"
                placeholder="8-digit number"
                maxLength={8}
                required
                value={formData.din}
                onChange={(e) => {
                  setFormData({ ...formData, din: e.target.value });
                  setDinValidation(null);
                }}
                onBlur={(e) => validateDIN(e.target.value)}
                className={
                  dinValidation === true
                    ? "border-green-500"
                    : dinValidation === false
                      ? "border-destructive"
                      : ""
                }
              />
              {dinValidation === true && <p className="text-sm text-green-600">Drug exists in database</p>}
              {dinValidation === false && <p className="text-sm text-destructive">Invalid DIN</p>}
            </div>

            <div className="space-y-2">
              <Label htmlFor="drugName">Drug Name *</Label>
              <Input
                id="drugName"
                required
                value={formData.drugName}
                onChange={(e) => setFormData({ ...formData, drugName: e.target.value })}
              />
            </div>
          </div>


          <div className="grid gap-4 md:grid-cols-2">
            <div className="space-y-2">
              <Label htmlFor="drugStrength">Drug Strength *</Label>
              <Input
                id="drugStrength"
                placeholder="e.g., 10mg"
                required
                value={formData.drugStrength}
                onChange={(e) => setFormData({ ...formData, drugStrength: e.target.value })}
              />
            </div>

            <div className="space-y-2">
              <Label htmlFor="drugQuantity">Quantity *</Label>
              <Input
                id="drugQuantity"
                placeholder="e.g., 30"
                type="number"
                required
                value={formData.drugQuantity}
                onChange={(e) => setFormData({ ...formData, drugQuantity: e.target.value })}
              />
            </div>
          </div>


          <div className="grid gap-4 md:grid-cols-2">
            <div className="space-y-2">
              <Label htmlFor="methodOfAdministration">Method of Administration *</Label>
              <Select
                value={formData.methodOfAdministration}
                onValueChange={(value) => setFormData({ ...formData, methodOfAdministration: value })}
                required
              >
                <SelectTrigger id="methodOfAdministration">
                  <SelectValue />
                </SelectTrigger>
                <SelectContent className="bg-popover z-50">
                  {allowedMethodsOfAdministration.map((method) => (
                    <SelectItem key={method} value={method}>
                      {method.replace(/_/g, " ").toLowerCase().replace(/\b\w/g, (c) => c.toUpperCase())}
                    </SelectItem>
                  ))}
                </SelectContent>
              </Select>
              {!validateMethodOfAdministration(formData.methodOfAdministration) &&
                formData.methodOfAdministration !== "" && (
                  <p className="text-sm text-destructive">Please select a valid method</p>
                )}
            </div>

            <div className="space-y-2">
              <Label htmlFor="frequencyOfAdministration">Frequency *</Label>
              <Input
                id="frequencyOfAdministration"
                placeholder="e.g., Once daily"
                required
                value={formData.frequencyOfAdministration}
                onChange={(e) => setFormData({ ...formData, frequencyOfAdministration: e.target.value })}
              />
            </div>
          </div>


          <div className="space-y-2">
            <Label htmlFor="otherOptionalConsiderations">Additional Instructions</Label>
            <Textarea
              id="otherOptionalConsiderations"
              placeholder="e.g., Take with food"
              value={formData.otherOptionalConsiderations}
              onChange={(e) => setFormData({ ...formData, otherOptionalConsiderations: e.target.value })}
            />
          </div>


          <div className="grid gap-4 md:grid-cols-2">
            <div className="space-y-2">
              <Label htmlFor="refillType">Refillable Type *</Label>
              <Select
                value={formData.refillType}
                onValueChange={(value) => setFormData({ ...formData, refillType: value })}
              >
                <SelectTrigger id="refillType">
                  <SelectValue />
                </SelectTrigger>
                <SelectContent className="bg-popover z-50">
                  {allowedRefillTypes.map((type) => (
                    <SelectItem key={type} value={type}>
                      {type.replace(/_/g, " ").toLowerCase().replace(/\b\w/g, (c) => c.toUpperCase())}
                    </SelectItem>
                  ))}
                </SelectContent>
              </Select>
              {!validateRefillType(formData.refillType) && (
                <p className="text-sm text-destructive">Please select a valid refill type</p>
              )}
            </div>

            <div className="space-y-2">
              <Label htmlFor="refillCount">Refill Count</Label>
              <Input
                id="refillCount"
                type="number"
                min="0"
                value={formData.refillCount}
                onChange={(e) => setFormData({ ...formData, refillCount: e.target.value })}
              />
            </div>
          </div>

          <DialogFooter>
            <Button type="button" variant="outline" onClick={() => onOpenChange(false)}>
              Cancel
            </Button>
            <Button type="submit">Create Prescription</Button>
          </DialogFooter>
        </form>
      </DialogContent>
    </Dialog>
  );
}
