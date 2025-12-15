import { useState } from "react";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Plus } from "lucide-react";
import CreateAgentDialog from "@/components/users/CreateAgentDialog";
import AgentList from "@/components/users/AgentList";

export default function Users() {
  const [isCreateOpen, setIsCreateOpen] = useState(false);

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold tracking-tight">User Management</h1>
          <p className="text-muted-foreground mt-2">
            Manage pharmacy agents and staff
          </p>
        </div>
        <Button onClick={() => setIsCreateOpen(true)}>
          <Plus className="h-4 w-4 mr-2" />
          Create Agent
        </Button>
      </div>

      <Card>
        <CardHeader>
          <CardTitle>Active Agents</CardTitle>
          <CardDescription>List of all pharmacy staff members</CardDescription>
        </CardHeader>
        <CardContent>
          <AgentList />
        </CardContent>
      </Card>

      <CreateAgentDialog open={isCreateOpen} onOpenChange={setIsCreateOpen} />
    </div>
  );
}
