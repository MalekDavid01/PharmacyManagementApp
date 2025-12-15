import { useState } from "react";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Plus, Search } from "lucide-react";
import { useToast } from "@/hooks/use-toast";
import RegisterPatientDialog from "@/components/patients/RegisterPatientDialog";
import EditPatientDialog from "@/components/patients/EditPatientDialog";
import PatientDetails from "@/components/patients/PatientDetails";
import { patientAPI } from "@/lib/api";

export default function Patients() {
  const [searchPHIN, setSearchPHIN] = useState("");
  const [isRegisterOpen, setIsRegisterOpen] = useState(false);
  const [isEditOpen, setIsEditOpen] = useState(false);
  const [selectedPatient, setSelectedPatient] = useState<any>(null);
  const { toast } = useToast();

  const handleSearch = async () => {
    if (!searchPHIN) {
      toast({
        title: "PHIN Required",
        description: "Please enter a PHIN to search",
        variant: "destructive",
      });
      return;
    }
    
    try {
      toast({
        title: "Searching...",
        description: `Looking up patient with PHIN: ${searchPHIN}`,
      });

      const patient = await patientAPI.getPatient(searchPHIN);
      setSelectedPatient(patient);
      
      toast({
        title: "Patient Found",
        description: "Patient details loaded successfully",
      });
    } catch (error: any) {
      toast({
        title: "Patient Not Found",
        description: error.message || "Unable to connect to server",
        variant: "destructive",
      });
    }
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold tracking-tight">Patient Management</h1>
          <p className="text-muted-foreground mt-2">
            Register and manage patient information
          </p>
        </div>
        <Button onClick={() => setIsRegisterOpen(true)}>
          <Plus className="h-4 w-4 mr-2" />
          Register Patient
        </Button>
      </div>

      {/* Search Patient */}
      <Card>
        <CardHeader>
          <CardTitle>Search Patient</CardTitle>
          <CardDescription>Enter PHIN to view patient details</CardDescription>
        </CardHeader>
        <CardContent>
          <div className="flex gap-2">
            <Input
              placeholder="Enter PHIN..."
              value={searchPHIN}
              onChange={(e) => setSearchPHIN(e.target.value)}
              onKeyDown={(e) => e.key === "Enter" && handleSearch()}
            />
            <Button onClick={handleSearch}>
              <Search className="h-4 w-4 mr-2" />
              Search
            </Button>
          </div>
        </CardContent>
      </Card>

      {/* Patient Details */}
      {selectedPatient && (
        <PatientDetails 
          patient={selectedPatient} 
          onEditClick={() => setIsEditOpen(true)}
        />
      )}

      <RegisterPatientDialog open={isRegisterOpen} onOpenChange={setIsRegisterOpen} />
      {selectedPatient && (
        <EditPatientDialog 
          open={isEditOpen} 
          onOpenChange={setIsEditOpen}
          patient={selectedPatient}
          onPatientUpdated={() => handleSearch()}
        />
      )}
    </div>
  );
}