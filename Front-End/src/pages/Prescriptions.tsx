import { useState } from "react";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Tabs, TabsContent, TabsList, TabsTrigger } from "@/components/ui/tabs";
import { Plus, Search } from "lucide-react";
import { useToast } from "@/hooks/use-toast";
import CreatePrescriptionDialog from "@/components/prescriptions/CreatePrescriptionDialog";
import PreparePrescriptions from "@/components/prescriptions/PreparePrescriptions";
import VerifyPrescriptions from "@/components/prescriptions/VerifyPrescriptions";
import RetrievePrescriptions from "@/components/prescriptions/RetrievePrescriptions";
import { prescriptionAPI } from "@/lib/api";
import { useAuth } from "@/contexts/AuthContext";


export default function Prescriptions() {
  const [searchPHIN, setSearchPHIN] = useState("");
  const [isCreateOpen, setIsCreateOpen] = useState(false);
  const [prescriptions, setPrescriptions] = useState([]);
  const { toast } = useToast();

  const { user } = useAuth();
  const isAgent = user?.role === "ROLE_AGENT";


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
      description: `Looking up prescriptions for PHIN: ${searchPHIN}`,
    });

    const result = await prescriptionAPI.listPrescriptions(searchPHIN);

    const list = Array.isArray(result) ? result : [];

    setPrescriptions(list);

    toast({
      title: "Prescriptions Found",
      description: `Found ${list.length} prescription(s)`,
    });
  } catch (error: any) {
    toast({
      title: "Search Failed",
      description: error.message || "Unable to connect to server",
      variant: "destructive",
    });
  }
};


  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold tracking-tight">Prescriptions</h1>
          <p className="text-muted-foreground mt-2">
            Manage prescriptions, prepare and verify fills
          </p>
        </div>
        <Button onClick={() => setIsCreateOpen(true)}>
          <Plus className="h-4 w-4 mr-2" />
          Create Prescription
        </Button>
      </div>

      <Card>
        <CardHeader>
          <CardTitle>Search Prescriptions</CardTitle>
          <CardDescription>Enter patient PHIN to view their prescriptions</CardDescription>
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

      {prescriptions.length > 0 && (
  <Card>
    <CardHeader>
      <CardTitle>Results for PHIN {searchPHIN}</CardTitle>
      <CardDescription>
        {prescriptions.length} prescription(s) found
      </CardDescription>
    </CardHeader>

    <CardContent>
      <div className="space-y-4">
        {prescriptions.map((rx, index) => (
          <Card key={index} className="border border-muted">
            <CardHeader>
              <CardTitle className="text-lg">
                {rx.drugName} ({rx.drugStrength})
              </CardTitle>
              <CardDescription>
                Status: <span className="font-medium">{rx.prescriptionStatus}</span>
              </CardDescription>
            </CardHeader>

            <CardContent className="grid grid-cols-2 gap-4">
              <div>
                <p className="text-sm text-muted-foreground">Drug ID</p>
                <p>{rx.drugId}</p>
              </div>

              <div>
                <p className="text-sm text-muted-foreground">Quantity</p>
                <p>{rx.drugQuantity}</p>
              </div>

              <div>
                <p className="text-sm text-muted-foreground">Administration</p>
                <p>{rx.methodOfAdministration}</p>
              </div>

              <div>
                <p className="text-sm text-muted-foreground">Frequency</p>
                <p>{rx.frequencyOfAdministration}</p>
              </div>

              <div>
                <p className="text-sm text-muted-foreground">Refills</p>
                <p>{rx.refillCount} ({rx.refillableType})</p>
              </div>

              <div className="col-span-2">
                <p className="text-sm text-muted-foreground">Notes</p>
                <p>{rx.otherOptionalConsiderations || "None"}</p>
              </div>
            </CardContent>
          </Card>
        ))}
      </div>
    </CardContent>
  </Card>
)}


      <Tabs defaultValue="prepare" className="space-y-4">
        <TabsList>
          <TabsTrigger value="prepare">Prepare Fill</TabsTrigger>

          {!isAgent && (
            <>
              <TabsTrigger value="verify">Verify Fill</TabsTrigger>
              <TabsTrigger value="retrieve">Retrieve Fill</TabsTrigger>
            </>
          )}
        </TabsList>

        <TabsContent value="prepare" className="space-y-4">
          <PreparePrescriptions />
        </TabsContent>

        {!isAgent && (
          <>
            <TabsContent value="verify" className="space-y-4">
              <VerifyPrescriptions />
            </TabsContent>

            <TabsContent value="retrieve" className="space-y-4">
              <RetrievePrescriptions />
            </TabsContent>
          </>
        )}
      </Tabs>


      <CreatePrescriptionDialog open={isCreateOpen} onOpenChange={setIsCreateOpen} />
    </div>
  );
}
