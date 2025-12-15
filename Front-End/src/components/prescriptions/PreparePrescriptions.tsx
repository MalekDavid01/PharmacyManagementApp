import { useState, useEffect } from "react";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Badge } from "@/components/ui/badge";
import { CheckCircle2 } from "lucide-react";
import { useToast } from "@/hooks/use-toast";
import { prescriptionAPI } from "@/lib/api";
import { useAuth } from "@/contexts/AuthContext";

export default function PreparePrescriptions() {
  const { toast } = useToast();
  const { user } = useAuth();
  const [prescriptions, setPrescriptions] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);
  const [preparing, setPreparing] = useState<Record<string, any>>({});

  useEffect(() => {
    const fetchPrescriptions = async () => {
      setLoading(true);
      try {
        const data = await prescriptionAPI.getAllPrescriptions("NEWLY_CREATED");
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

  const startPreparing = (prescription: any) => {
    setPreparing({
      ...preparing,
      [prescription.prescriptionId]: {
        lotNumber: "",
        expiryDate: "",
      },
    });
  };

  const handlePrepare = async (prescriptionId: string) => {
    const data = preparing[prescriptionId];
    if (!data?.lotNumber || !data?.expiryDate) {
      toast({
        title: "Missing Information",
        description: "Please fill in all preparation details",
        variant: "destructive",
      });
      return;
    }

    if (!user?.username) {
      toast({
        title: "Authentication Error",
        description: "User not logged in",
        variant: "destructive",
      });
      return;
    }

    try {
      await prescriptionAPI.preparePrescription(prescriptionId, {
        lotNumber: data.lotNumber,
        expiryDate: data.expiryDate,
        operatingAgentUsername: user.username,
      });

      toast({
        title: "Prescription Prepared",
        description: `Prescription ${prescriptionId} marked as prepared`,
      });

      // Remove from list and clear preparing state
      setPrescriptions(prev => prev.filter(p => p.prescriptionId !== prescriptionId));
      const newPreparing = { ...preparing };
      delete newPreparing[prescriptionId];
      setPreparing(newPreparing);
    } catch (error: any) {
      toast({
        title: "Failed to Prepare Prescription",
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
        Prescriptions with status "Newly Created" that need to be prepared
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
              <Badge variant="outline" className="bg-primary/10 text-primary border-primary">
                Newly Created
              </Badge>
            </div>
          </CardHeader>
          <CardContent className="space-y-4">
            <div className="grid gap-2 text-sm">
              <div className="flex justify-between">
                <span className="text-muted-foreground">Medication:</span>
                <span className="font-medium">{prescription.drugName} {prescription.drugStrength}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-muted-foreground">Quantity:</span>
                <span className="font-medium">{prescription.drugQuantity}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-muted-foreground">Frequency:</span>
                <span className="font-medium">{prescription.frequencyOfAdministration}</span>
              </div>
              {prescription.otherOptionalConsiderations && (
                <div className="flex justify-between">
                  <span className="text-muted-foreground">Notes:</span>
                  <span className="font-medium">{prescription.otherOptionalConsiderations}</span>
                </div>
              )}
            </div>

            {preparing[prescription.prescriptionId] ? (
              <div className="space-y-4 pt-4 border-t">
                <div className="grid gap-4 md:grid-cols-2">
                  <div className="space-y-2">
                    <Label htmlFor={`lot-${prescription.prescriptionId}`}>Lot Number *</Label>
                    <Input
                      id={`lot-${prescription.prescriptionId}`}
                      value={preparing[prescription.prescriptionId].lotNumber}
                      onChange={(e) =>
                        setPreparing({
                          ...preparing,
                          [prescription.prescriptionId]: {
                            ...preparing[prescription.prescriptionId],
                            lotNumber: e.target.value,
                          },
                        })
                      }
                    />
                  </div>
                  <div className="space-y-2">
                    <Label htmlFor={`expiry-${prescription.prescriptionId}`}>Expiry Date *</Label>
                    <Input
                      id={`expiry-${prescription.prescriptionId}`}
                      type="date"
                      value={preparing[prescription.prescriptionId].expiryDate}
                      onChange={(e) =>
                        setPreparing({
                          ...preparing,
                          [prescription.prescriptionId]: {
                            ...preparing[prescription.prescriptionId],
                            expiryDate: e.target.value,
                          },
                        })
                      }
                    />
                  </div>
                </div>
                <p className="text-sm text-muted-foreground">
                  Prepared by: <span className="font-medium">{user?.username}</span>
                </p>
                <div className="flex gap-2">
                  <Button
                    onClick={() => handlePrepare(prescription.prescriptionId)}
                    className="flex-1"
                  >
                    <CheckCircle2 className="h-4 w-4 mr-2" />
                    Mark as Prepared
                  </Button>
                  <Button
                    variant="outline"
                    onClick={() => {
                      const newPreparing = { ...preparing };
                      delete newPreparing[prescription.prescriptionId];
                      setPreparing(newPreparing);
                    }}
                  >
                    Cancel
                  </Button>
                </div>
              </div>
            ) : (
              <Button onClick={() => startPreparing(prescription)} className="w-full">
                Start Preparation
              </Button>
            )}
          </CardContent>
        </Card>
      ))}

      {prescriptions.length === 0 && (
        <Card>
          <CardContent className="py-8 text-center text-muted-foreground">
            No prescriptions pending preparation
          </CardContent>
        </Card>
      )}
    </div>
  );
}