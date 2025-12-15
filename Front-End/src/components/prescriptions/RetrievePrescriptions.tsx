import { useState, useEffect } from "react";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Badge } from "@/components/ui/badge";
import { Eye, CheckCircle } from "lucide-react";
import { useToast } from "@/hooks/use-toast";
import { prescriptionAPI } from "@/lib/api";
import { useAuth } from "@/contexts/AuthContext";

export default function RetrievePrescriptions() {
  const { toast } = useToast();
  const { user } = useAuth();
  const [prescriptions, setPrescriptions] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchPrescriptions = async () => {
      setLoading(true);
      try {
        const data = await prescriptionAPI.getAllPrescriptions("VERIFIED");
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

  const handleRetrieve = async (prescriptionId: string) => {
    try {
      await prescriptionAPI.retrievePrescription(prescriptionId, {
        retrievedBy: user?.username || 'Unknown',
      });
      
      toast({
        title: "Success",
        description: "Prescription marked as retrieved",
      });

      // Remove from list after successful retrieval
      setPrescriptions(prev => prev.filter(p => p.prescriptionId !== prescriptionId));
    } catch (error: any) {
      toast({
        title: "Error",
        description: error.message || "Failed to mark prescription as retrieved",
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

  if (prescriptions.length === 0) {
    return (
      <Card>
        <CardContent className="pt-6">
          <p className="text-muted-foreground text-center">
            No verified prescriptions pending retrieval
          </p>
        </CardContent>
      </Card>
    );
  }

  return (
    <div className="space-y-4">
      {prescriptions.map((prescription) => (
        <Card key={prescription.prescriptionId}>
          <CardHeader>
            <div className="flex items-start justify-between">
              <div>
                <CardTitle className="flex items-center gap-2">
                  Prescription #{prescription.prescriptionId}
                  <Badge variant="outline">Verified</Badge>
                </CardTitle>
                <CardDescription>
                  PHIN: {prescription.patientPHIN}
                </CardDescription>
              </div>
            </div>
          </CardHeader>
          <CardContent className="space-y-4">
            <div className="grid grid-cols-2 gap-4">
              <div>
                <p className="text-sm font-medium">Medication</p>
                <p className="text-sm text-muted-foreground">
                  {prescription.drugName} {prescription.drugStrength}
                </p>
              </div>
              <div>
                <p className="text-sm font-medium">Quantity</p>
                <p className="text-sm text-muted-foreground">{prescription.drugQuantity}</p>
              </div>
              <div className="col-span-2">
                <p className="text-sm font-medium">Frequency</p>
                <p className="text-sm text-muted-foreground">{prescription.frequencyOfAdministration}</p>
              </div>
              {prescription.otherOptionalConsiderations && (
                <div className="col-span-2">
                  <p className="text-sm font-medium">Notes</p>
                  <p className="text-sm text-muted-foreground">{prescription.otherOptionalConsiderations}</p>
                </div>
              )}
              <div>
                <p className="text-sm font-medium">Prepared By</p>
                <p className="text-sm text-muted-foreground">{prescription.preparedBy}</p>
              </div>
              <div>
                <p className="text-sm font-medium">Verified By</p>
                <p className="text-sm text-muted-foreground">{prescription.verifiedBy}</p>
              </div>
            </div>

            <div className="flex gap-2">
              <Button
                onClick={() => handleRetrieve(prescription.prescriptionId)}
                className="flex-1"
              >
                <CheckCircle className="h-4 w-4 mr-2" />
                Mark as Retrieved
              </Button>
            </div>
          </CardContent>
        </Card>
      ))}
    </div>
  );
}