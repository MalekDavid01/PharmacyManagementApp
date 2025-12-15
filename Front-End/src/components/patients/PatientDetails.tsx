import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Badge } from "@/components/ui/badge";
import { Edit } from "lucide-react";

interface PatientDetailsProps {
  patient: any;
  onEditClick: () => void;
}

export default function PatientDetails({ patient, onEditClick }: PatientDetailsProps) {
  return (
    <Card>
      <CardHeader>
        <div className="flex items-center justify-between">
          <CardTitle>Patient Details</CardTitle>
          <Button variant="outline" onClick={onEditClick}>
            <Edit className="h-4 w-4 mr-2" />
            Edit Patient
          </Button>
        </div>
      </CardHeader>
      <CardContent className="space-y-6">
        <div className="grid gap-4 md:grid-cols-2">
          <div>
            <p className="text-sm text-muted-foreground">PHIN</p>
            <p className="font-medium">{patient.phin}</p>
          </div>
          <div>
            <p className="text-sm text-muted-foreground">PMIN</p>
            <p className="font-medium">{patient.pmin || "N/A"}</p>
          </div>
          <div>
            <p className="text-sm text-muted-foreground">Full Name</p>
            <p className="font-medium">
              {patient.firstName} {patient.lastName}
            </p>
          </div>
          <div>
            <p className="text-sm text-muted-foreground">Gender</p>
            <p className="font-medium">{patient.gender}</p>
          </div>
          <div>
            <p className="text-sm text-muted-foreground">Date of Birth</p>
            <p className="font-medium">{patient.dateOfBirth}</p>
          </div>
          <div>
            <p className="text-sm text-muted-foreground">Language</p>
            <p className="font-medium">{patient.language}</p>
          </div>
        </div>

        <div className="space-y-2 pt-4 border-t">
          <p className="text-sm text-muted-foreground">Drug Allergies/Intolerances</p>
          <div className="flex flex-wrap gap-2">
            {patient.drugAllergiesOrIntolerances?.length > 0 ? (
              patient.drugAllergiesOrIntolerances.map((allergy: string, index: number) => (
                <Badge key={index} variant="outline" className="bg-destructive/10 text-destructive border-destructive">
                  {allergy}
                </Badge>
              ))
            ) : (
              <p className="text-sm text-muted-foreground">None reported</p>
            )}
          </div>
        </div>

        <div className="space-y-2 pt-4 border-t">
          <p className="text-sm text-muted-foreground">Current Prescription Medications</p>
          <div className="flex flex-wrap gap-2">
            {patient.currentPrescriptionMedications?.length > 0 ? (
              patient.currentPrescriptionMedications.map((med: number, index: number) => (
                <Badge key={index} variant="outline" className="bg-primary/10 text-primary border-primary">
                  Drug ID: {med}
                </Badge>
              ))
            ) : (
              <p className="text-sm text-muted-foreground">None</p>
            )}
          </div>
        </div>

        <div className="space-y-2 pt-4 border-t">
          <p className="text-sm font-semibold">Address</p>
          <div className="text-sm">
            {patient.address?.streetNumber && patient.address?.street ? (
              <>
                <p>
                  {patient.address.streetNumber} {patient.address.street}
                  {patient.address.unit ? `, Unit ${patient.address.unit}` : ""}
                </p>
                <p>
                  {patient.address.city}, {patient.address.postalCode}
                </p>
              </>
            ) : (
              <p className="text-muted-foreground">No address on file</p>
            )}
          </div>
        </div>
      </CardContent>
    </Card>
  );
}