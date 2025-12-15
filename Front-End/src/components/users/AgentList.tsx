import { useState, useEffect } from "react";
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from "@/components/ui/table";
import { Button } from "@/components/ui/button";
import { Edit, UserX } from "lucide-react";
import { useToast } from "@/hooks/use-toast";
import { userAPI } from "@/lib/api";
import EditAgentDialog from "./EditAgentDialog";

export default function AgentList() {
  const { toast } = useToast();
  const [agents, setAgents] = useState<any[]>([]);
  const [pharmacists, setPharmacists] = useState<any[]>([]);
  const [loading, setLoading] = useState(false);
  const [editAgent, setEditAgent] = useState<any | null>(null);
  const [isEditOpen, setIsEditOpen] = useState(false);

  useEffect(() => {
    loadUsers();
  }, []);

  interface User {
    username: string;
    firstname: string;
    lastname: string;
    email: string;
    role?: string;
    status?: string;
    password?: string;
  }

  interface GetAllUsersResponse {
    agents: User[];
    pharmacists: User[];
  }


  const loadUsers = async () => {
    setLoading(true);
    try {
      const data: GetAllUsersResponse = await userAPI.getAllAgents();
      setAgents(Array.isArray(data.agents) ? data.agents : []);
      setPharmacists(Array.isArray(data.pharmacists) ? data.pharmacists : []);
    } catch (error: any) {
      toast({
        title: "Failed to Load Users",
        description: error.message || "Unable to fetch users",
        variant: "destructive",
      });
      setAgents([]);
      setPharmacists([]);
    } finally {
      setLoading(false);
    }
  };

  const handleEdit = (agent: any) => {
    setEditAgent(agent);
    setIsEditOpen(true);
  };


  const handleUnregister = async (username: string) => {
    try {
      await userAPI.unregisterAgent(username);
      toast({
        title: "User Deactivated",
        description: `User ${username} has been set to inactive`,
      });
      loadUsers();
    } catch (error: any) {
      toast({
        title: "Failed to Deactivate User",
        description: error.message || "Unable to connect to server",
        variant: "destructive",
      });
    }
  };

const renderTable = (title: string, users: any[]) => (
  <div className="border rounded-lg mb-6">
    <h2 className="px-4 py-2 font-bold">{title}</h2>
    <Table>
      <TableHeader>
        <TableRow>
          <TableHead>Username</TableHead>
          <TableHead>Full Name</TableHead>
          <TableHead>Email</TableHead>
          <TableHead>Password</TableHead>
          <TableHead className="text-right">Actions</TableHead>
        </TableRow>
      </TableHeader>

      <TableBody>
        {loading ? (
          <TableRow>
            <TableCell colSpan={7} className="text-center text-muted-foreground">
              Loading {title.toLowerCase()}...
            </TableCell>
          </TableRow>
        ) : users.length === 0 ? (
          <TableRow>
            <TableCell colSpan={7} className="text-center text-muted-foreground">
              No {title.toLowerCase()} found
            </TableCell>
          </TableRow>
        ) : (
          users.map((user) => (
            <TableRow key={user.username}>
              <TableCell className="font-medium">{user.username}</TableCell>

              {/* Full Name */}
              <TableCell>
                {user.firstname} {user.lastname}
              </TableCell>

              <TableCell>{user.email}</TableCell>

              {/* Password */}
              <TableCell>{user.password || "N/A"}</TableCell>

              <TableCell className="text-right">
                <div className="flex justify-end gap-2">
                  <Button variant="ghost" size="sm" onClick={() => handleEdit(user)}>
                    <Edit className="h-4 w-4" />
                  </Button>
                  <Button variant="ghost" size="sm" onClick={() => handleUnregister(user.username)}>
                    <UserX className="h-4 w-4" />
                  </Button>
                </div>
              </TableCell>
            </TableRow>
          ))
        )}
      </TableBody>
    </Table>
  </div>
);


  return (
    <div>
      {renderTable("Pharmacists", pharmacists)}
      {renderTable("Agents", agents)}

      <EditAgentDialog
        open={isEditOpen}
        onOpenChange={setIsEditOpen}
        agent={editAgent}
        onAgentUpdated={loadUsers}
      />
    </div>
  );
}
