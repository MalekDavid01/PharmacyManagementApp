import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from "@/components/ui/table";
import { Badge } from "@/components/ui/badge";
import { useEffect, useState } from "react";
import { prescriptionAPI } from "@/lib/api";
import { useToast } from "@/hooks/use-toast";

const statusColors: Record<string, string> = {
  NEWLY_CREATED: "bg-primary/10 text-primary border-primary",
  PREPARED: "bg-warning/10 text-warning border-warning",
  VERIFIED: "bg-success/10 text-success border-success",
  RETRIEVED: "bg-muted text-muted-foreground border-border",
};

const statusLabels: Record<string, string> = {
  NEWLY_CREATED: "Newly Created",
  PREPARED: "Prepared",
  VERIFIED: "Verified",
  RETRIEVED: "Retrieved",
};

export default function PrescriptionList() {
  const [prescriptions, setPrescriptions] = useState<any[]>([]);
  const [loading, setLoading] = useState(false);
  const { toast } = useToast();

  useEffect(() => {
    const fetchPrescriptions = async () => {
      setLoading(true);
      try {
        const data = await prescriptionAPI.getAllPrescriptions("all");
        setPrescriptions(Array.isArray(data) ? data : []);
      } catch (error: any) {
        console.error("Failed to fetch prescriptions:", error);
        toast({
          title: "Error",
          description: error.message || "Failed to fetch prescriptions from server",
          variant: "destructive",
        });
        setPrescriptions([]);
      } finally {
        setLoading(false);
      }
    };

    fetchPrescriptions();
  }, [toast]);

  return (
    <div className="border rounded-lg">
      <Table>
        <TableHeader>
          <TableRow>
            <TableHead>Prescription ID</TableHead>
            <TableHead>PHIN</TableHead>
            <TableHead>Medication</TableHead>
            <TableHead>Status</TableHead>
            <TableHead>Date</TableHead>
          </TableRow>
        </TableHeader>
        <TableBody>
          {loading ? (
            <TableRow>
              <TableCell colSpan={5} className="text-center">
                Loading prescriptions...
              </TableCell>
            </TableRow>
          ) : prescriptions.length === 0 ? (
            <TableRow>
              <TableCell colSpan={5} className="text-center">
                No prescriptions found.
              </TableCell>
            </TableRow>
          ) : (
            prescriptions.map((prescription) => (
            <TableRow key={prescription.prescriptionId}>
              <TableCell className="font-medium">{prescription.prescriptionId}</TableCell>
              <TableCell>{prescription.patientPHIN}</TableCell>
              <TableCell>{prescription.drugName} {prescription.drugStrength}</TableCell>
              <TableCell>
                <Badge variant="outline" className={statusColors[prescription.prescriptionStatus]}>
                  {statusLabels[prescription.prescriptionStatus] || prescription.prescriptionStatus}
                </Badge>
              </TableCell>
              <TableCell>{prescription.prescriptionDate}</TableCell>
            </TableRow>
            ))
          )}
        </TableBody>
      </Table>
    </div>
  );
}