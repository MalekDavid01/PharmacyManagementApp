import { useState, useEffect } from "react";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Badge } from "@/components/ui/badge";
import { CheckCircle2, Eye } from "lucide-react";
import { useToast } from "@/hooks/use-toast";
import { prescriptionAPI } from "@/lib/api";
import { useAuth } from "@/contexts/AuthContext";

export default function VerifyPrescriptions() {
  const { toast } = useToast();
  const { user } = useAuth();
  const [prescriptions, setPrescriptions] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchPrescriptions = async () => {
      setLoading(true);
      try {
        const data = await prescriptionAPI.getAllPrescriptions("PREPARED");
        setPrescriptions(Array.isArray(data) ? data : []);
      } catch (error: any) {
        toast({
          title: "Error",
          description: error.message || "Failed to fetch prescriptions",
          variant: "destructive",
        });
        setPrescriptions([]);
      } finally {
        setLoading(false);
      }
    };

    fetchPrescriptions();
  }, [toast]);

const handleVerify = async (prescriptionId: string) => {
  try {
    await prescriptionAPI.verifyPrescription(
      prescriptionId,
      user?.username || "unknown"
    );

    toast({
      title: "Prescription Verified",
      description: `Prescription ${prescriptionId} has been verified and is ready for pickup`,
    });

    setPrescriptions(prev =>
      prev.filter(p => p.prescriptionId !== prescriptionId)
    );
  } catch (error: any) {
    toast({
      title: "Failed to Verify Prescription",
      description: error.message || "Unable to connect to server",
      variant: "destructive",
    });
  }
};



  if (loading) {
    return (
      <Card>
        <CardContent className="py-8 text-center text-muted-foreground">
          Loading prescriptions...
        </CardContent>
      </Card>
    );
  }

  return (
    <div className="space-y-4">
      <p className="text-sm text-muted-foreground">
        Prescriptions with status "Prepared" that need verification
      </p>

      {prescriptions.map((prescription) => (
        <Card key={prescription.prescriptionId}>
          <CardHeader>
            <div className="flex items-center justify-between">
              <div>
                <CardTitle className="text-lg">
                  Prescription #{prescription.prescriptionId}
                </CardTitle>
                <CardDescription>PHIN: {prescription.patientPHIN}</CardDescription>
              </div>
              <Badge variant="outline" className="bg-warning/10 text-warning border-warning">
                Prepared
              </Badge>
            </div>
          </CardHeader>
          <CardContent className="space-y-4">
            <div className="grid gap-3">
              <div className="grid grid-cols-2 gap-2 text-sm">
                <div>
                  <span className="text-muted-foreground">Medication:</span>
                  <p className="font-medium">{prescription.drugName} {prescription.drugStrength}</p>
                </div>
                <div>
                  <span className="text-muted-foreground">Quantity:</span>
                  <p className="font-medium">{prescription.drugQuantity}</p>
                </div>
                <div>
                  <span className="text-muted-foreground">Lot Number:</span>
                  <p className="font-medium">{prescription.lotNumber}</p>
                </div>
                <div>
                  <span className="text-muted-foreground">Expiry Date:</span>
                  <p className="font-medium">{prescription.expiryDate}</p>
                </div>
                <div className="col-span-2">
                  <span className="text-muted-foreground">Frequency:</span>
                  <p className="font-medium">{prescription.frequencyOfAdministration}</p>
                </div>
                {prescription.otherOptionalConsiderations && (
                  <div className="col-span-2">
                    <span className="text-muted-foreground">Notes:</span>
                    <p className="font-medium">{prescription.otherOptionalConsiderations}</p>
                  </div>
                )}
                <div className="col-span-2">
                  <span className="text-muted-foreground">Prepared By:</span>
                  <p className="font-medium">{prescription.preparedBy}</p>
                </div>
              </div>
            </div>

            <div className="flex gap-2 pt-4 border-t">
              <Button
                onClick={() => handleVerify(prescription.prescriptionId)}
                className="flex-1"
              >
                <CheckCircle2 className="h-4 w-4 mr-2" />
                Verify Prescription
              </Button>
            </div>
          </CardContent>
        </Card>
      ))}

      {prescriptions.length === 0 && (
        <Card>
          <CardContent className="py-8 text-center text-muted-foreground">
            No prescriptions pending verification
          </CardContent>
        </Card>
      )}
    </div>
  );
}