import { useState } from "react";
import { Dialog, DialogContent, DialogDescription, DialogFooter, DialogHeader, DialogTitle } from "@/components/ui/dialog";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select";
import { Textarea } from "@/components/ui/textarea";
import { useToast } from "@/hooks/use-toast";
import { patientAPI } from "@/lib/api";

interface RegisterPatientDialogProps {
  open: boolean;
  onOpenChange: (open: boolean) => void;
}

export default function RegisterPatientDialog({ open, onOpenChange }: RegisterPatientDialogProps) {
  const { toast } = useToast();
  const [formData, setFormData] = useState({
    phin: "",
    firstName: "",
    lastName: "",
    gender: "MALE",
    dateOfBirth: "",
    language: "ENGLISH",
    drugAllergies: "",
    currentMedications: "",
    pmin: "",
    street: "",
    streetNumber: "",
    unit: "",
    city: "",
    postalCode: "",
  });

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    
    try {
      await patientAPI.registerPatient({
        PHIN: formData.phin,
        firstName: formData.firstName,
        lastName: formData.lastName,
        gender: formData.gender,
        dateOfBirth: formData.dateOfBirth,
        language: formData.language,
        drugAllergiesOrIntolerances: formData.drugAllergies
          ? formData.drugAllergies.split(',').map(a => a.trim())
          : undefined,
        currentPrescriptionMedications: formData.currentMedications
          ? formData.currentMedications.split(',').map(m => parseInt(m.trim())).filter(n => !isNaN(n))
          : undefined,
        PMIN: formData.pmin || undefined,
        address: {
          street: formData.street || undefined,
          streetNumber: formData.streetNumber ? parseInt(formData.streetNumber) : undefined,
          unit: formData.unit ? parseInt(formData.unit) : undefined,
          city: formData.city || undefined,
          postalCode: formData.postalCode || undefined,
        },
      });

      toast({
        title: "Patient Registered",
        description: `Patient ${formData.firstName} ${formData.lastName} has been registered successfully`,
      });
      
      onOpenChange(false);
    } catch (error: any) {
      toast({
        title: "Failed to Register Patient",
        description: error.message || "Unable to connect to server",
        variant: "destructive",
      });
    }
  };

  return (
    <Dialog open={open} onOpenChange={onOpenChange}>
      <DialogContent className="max-w-3xl max-h-[90vh] overflow-y-auto">
        <DialogHeader>
          <DialogTitle>Register New Patient</DialogTitle>
          <DialogDescription>
            Enter patient information to create a new record
          </DialogDescription>
        </DialogHeader>
        <form onSubmit={handleSubmit} className="space-y-4">
          <div className="grid gap-4 md:grid-cols-2">
            <div className="space-y-2">
              <Label htmlFor="phin">PHIN *</Label>
              <Input
                id="phin"
                required
                value={formData.phin}
                onChange={(e) => setFormData({ ...formData, phin: e.target.value })}
              />
            </div>
            <div className="space-y-2">
              <Label htmlFor="pmin">PMIN</Label>
              <Input
                id="pmin"
                value={formData.pmin}
                onChange={(e) => setFormData({ ...formData, pmin: e.target.value })}
              />
            </div>
          </div>

          <div className="grid gap-4 md:grid-cols-2">
            <div className="space-y-2">
              <Label htmlFor="firstName">First Name *</Label>
              <Input
                id="firstName"
                required
                value={formData.firstName}
                onChange={(e) => setFormData({ ...formData, firstName: e.target.value })}
              />
            </div>
            <div className="space-y-2">
              <Label htmlFor="lastName">Last Name *</Label>
              <Input
                id="lastName"
                required
                value={formData.lastName}
                onChange={(e) => setFormData({ ...formData, lastName: e.target.value })}
              />
            </div>
          </div>

          <div className="grid gap-4 md:grid-cols-3">
            <div className="space-y-2">
              <Label htmlFor="gender">Gender *</Label>
              <Select
                value={formData.gender}
                onValueChange={(value) => setFormData({ ...formData, gender: value })}
              >
                <SelectTrigger id="gender">
                  <SelectValue />
                </SelectTrigger>
                <SelectContent>
                  <SelectItem value="MALE">Male</SelectItem>
                  <SelectItem value="FEMALE">Female</SelectItem>
                  <SelectItem value="OTHER">Other</SelectItem>
                </SelectContent>
              </Select>
            </div>
            <div className="space-y-2">
              <Label htmlFor="dateOfBirth">Date of Birth *</Label>
              <Input
                id="dateOfBirth"
                type="date"
                required
                value={formData.dateOfBirth}
                onChange={(e) => setFormData({ ...formData, dateOfBirth: e.target.value })}
              />
            </div>
            <div className="space-y-2">
              <Label htmlFor="language">Language *</Label>
              <Select
                value={formData.language}
                onValueChange={(value) => setFormData({ ...formData, language: value })}
              >
                <SelectTrigger id="language">
                  <SelectValue />
                </SelectTrigger>
                <SelectContent>
                  <SelectItem value="ENGLISH">English</SelectItem>
                  <SelectItem value="FRENCH">French</SelectItem>
                  <SelectItem value="OTHER">Other</SelectItem>
                </SelectContent>
              </Select>
            </div>
          </div>

          <div className="space-y-2">
            <Label htmlFor="drugAllergies">Drug Allergies/Intolerances</Label>
            <Textarea
              id="drugAllergies"
              placeholder="Separate multiple allergies with commas"
              value={formData.drugAllergies}
              onChange={(e) => setFormData({ ...formData, drugAllergies: e.target.value })}
            />
          </div>

          <div className="space-y-2">
            <Label htmlFor="currentMedications">Current Prescription Medications (DIMs)</Label>
            <Textarea
              id="currentMedications"
              placeholder="Separate multiple DIM numbers with commas (e.g., 12345, 67890)"
              value={formData.currentMedications}
              onChange={(e) => setFormData({ ...formData, currentMedications: e.target.value })}
            />
          </div>

          <div className="space-y-4 pt-4 border-t">
            <h3 className="font-semibold">Address</h3>
            <div className="grid gap-4 md:grid-cols-3">
              <div className="space-y-2">
                <Label htmlFor="streetNumber">Street Number</Label>
                <Input
                  id="streetNumber"
                  type="number"
                  value={formData.streetNumber}
                  onChange={(e) => setFormData({ ...formData, streetNumber: e.target.value })}
                />
              </div>
              <div className="space-y-2">
                <Label htmlFor="street">Street</Label>
                <Input
                  id="street"
                  value={formData.street}
                  onChange={(e) => setFormData({ ...formData, street: e.target.value })}
                />
              </div>
              <div className="space-y-2">
                <Label htmlFor="unit">Unit</Label>
                <Input
                  id="unit"
                  type="number"
                  value={formData.unit}
                  onChange={(e) => setFormData({ ...formData, unit: e.target.value })}
                />
              </div>
            </div>
            <div className="grid gap-4 md:grid-cols-2">
              <div className="space-y-2">
                <Label htmlFor="city">City</Label>
                <Input
                  id="city"
                  value={formData.city}
                  onChange={(e) => setFormData({ ...formData, city: e.target.value })}
                />
              </div>
              <div className="space-y-2">
                <Label htmlFor="postalCode">Postal Code</Label>
                <Input
                  id="postalCode"
                  value={formData.postalCode}
                  onChange={(e) => setFormData({ ...formData, postalCode: e.target.value })}
                />
              </div>
            </div>
          </div>

          <DialogFooter>
            <Button type="button" variant="outline" onClick={() => onOpenChange(false)}>
              Cancel
            </Button>
            <Button type="submit">Register Patient</Button>
          </DialogFooter>
        </form>
      </DialogContent>
    </Dialog>
  );
}