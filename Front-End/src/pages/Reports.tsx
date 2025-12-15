import { useState } from "react";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { FileDown } from "lucide-react";
import { useToast } from "@/hooks/use-toast";
import { reportAPI, medicationAPI } from "@/lib/api";

export default function Reports() {
  const [din, setDin] = useState("");
  const [startDate, setStartDate] = useState("");
  const [endDate, setEndDate] = useState("");
  const { toast } = useToast();
  const [reportResult, setReportResult] = useState(null);

const handleGenerateReport = async () => {
  if (!din || !startDate || !endDate) {
    toast({
      title: "Missing Information",
      description: "Please fill in all fields",
      variant: "destructive",
    });
    return;
  }

  // Validate DIN first
  try {
    const { valid } = await medicationAPI.validateDIN(din);

    if (!valid) {
      toast({
        title: "Invalid DIN",
        description: "The DIN you entered is not valid. Please check and try again.",
        variant: "destructive",
      });
      return;
    }
  } catch (error: any) {
    toast({
      title: "DIN Validation Failed",
      description: error.message || "Unable to validate DIN with the server",
      variant: "destructive",
    });
    return;
  }

  // Convert to ISO timestamps
  const startISO = new Date(startDate + "T00:00:00").toISOString();
  const endISO = new Date(endDate + "T23:59:59").toISOString();

  try {
    toast({
      title: "Generating Report...",
      description: "Your drug report is being generated",
    });

    const report = await reportAPI.getDrugReport(din, startISO, endISO);
    setReportResult(report);

    toast({
      title: "Report Generated",
      description: "Your drug report is ready for download",
    });

  } catch (error: any) {
    toast({
      title: "Failed to Generate Report",
      description: error.message || "Unable to connect to server",
      variant: "destructive",
    });
  }
};




  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-3xl font-bold tracking-tight">Drug Reports</h1>
        <p className="text-muted-foreground mt-2">
          Generate and download drug usage reports
        </p>
      </div>

      <Card>
        <CardHeader>
          <CardTitle>Generate Drug Report</CardTitle>
          <CardDescription>
            Create a report for a specific drug within a date range
          </CardDescription>
        </CardHeader>
        <CardContent className="space-y-4">
          <div className="space-y-2">
            <Label htmlFor="din">Drug Identification Number (DIN)</Label>
            <Input
              id="din"
              placeholder="Enter DIN..."
              value={din}
              onChange={(e) => setDin(e.target.value)}
            />
          </div>

          <div className="grid gap-4 md:grid-cols-2">
            <div className="space-y-2">
              <Label htmlFor="startDate">Start Date</Label>
              <Input
                id="startDate"
                type="date"
                value={startDate}
                onChange={(e) => setStartDate(e.target.value)}
              />
            </div>
            <div className="space-y-2">
              <Label htmlFor="endDate">End Date</Label>
              <Input
                id="endDate"
                type="date"
                value={endDate}
                onChange={(e) => setEndDate(e.target.value)}
              />
            </div>
          </div>

          <Button onClick={handleGenerateReport} className="w-full">
            <FileDown className="h-4 w-4 mr-2" />
            Generate Report
          </Button>
        </CardContent>
      </Card>

      {reportResult && (
  <Card className="mt-6">
    <CardHeader>
      <CardTitle>Drug Report Summary</CardTitle>
      <CardDescription>
        Report for DIN {reportResult.din}
      </CardDescription>
    </CardHeader>
    <CardContent className="space-y-3">
      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">

        <div className="space-y-1">
          <p className="text-sm font-medium text-muted-foreground">DIN</p>
          <p className="text-lg font-semibold">{reportResult.din}</p>
        </div>

        <div className="space-y-1">
          <p className="text-sm font-medium text-muted-foreground">Total Quantity Prescribed</p>
          <p className="text-lg font-semibold">{reportResult.totalQuantityPrescribed}</p>
        </div>

        <div className="space-y-1">
          <p className="text-sm font-medium text-muted-foreground">Number of Prescriptions</p>
          <p className="text-lg font-semibold">{reportResult.numberPrescription}</p>
        </div>

        <div className="space-y-1">
          <p className="text-sm font-medium text-muted-foreground">Start Date</p>
          <p className="text-lg font-semibold">
            {new Date(reportResult.startDate).toLocaleString()}
          </p>
        </div>

        <div className="space-y-1">
          <p className="text-sm font-medium text-muted-foreground">End Date</p>
          <p className="text-lg font-semibold">
            {new Date(reportResult.endDate).toLocaleString()}
          </p>
        </div>

      </div>
    </CardContent>
  </Card>
)}


      <Card>
        <CardHeader>
          <CardTitle>About Drug Reports</CardTitle>
        </CardHeader>
        <CardContent className="prose prose-sm max-w-none">
          <p className="text-muted-foreground">
            Drug reports provide detailed information about medication dispensing patterns, including
            quantities, dates, and patient demographics. These reports can be used for inventory
            management, compliance monitoring, and trend analysis.
          </p>
        </CardContent>
      </Card>
    </div>
  );
}
