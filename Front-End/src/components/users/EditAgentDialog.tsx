import { useState, useEffect } from "react";
import {
  Dialog,
  DialogContent,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from "@/components/ui/dialog";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { useToast } from "@/hooks/use-toast";
import { userAPI } from "@/lib/api";

interface EditAgentDialogProps {
  open: boolean;
  onOpenChange: (open: boolean) => void;
  agent: any | null;
  onAgentUpdated: () => void;
}

export default function EditAgentDialog({
  open,
  onOpenChange,
  agent,
  onAgentUpdated,
}: EditAgentDialogProps) {
  const { toast } = useToast();

  const [form, setForm] = useState({
    username: "",
    firstname: "",
    lastname: "",
    email: "",
    password: "",
  });

  // Load form when dialog opens
  useEffect(() => {
    if (agent) {
      setForm({
        username: agent.username || "",
        firstname: agent.firstname || "",
        lastname: agent.lastname || "",
        email: agent.email || "",
        password: agent.password || "",
      });
    }
  }, [agent]);

  const handleChange = (field: string, value: string) => {
    setForm((prev) => ({ ...prev, [field]: value }));
  };

  const handleSave = async () => {
    try {
      await userAPI.updateAgent(form.username, {
        firstname: form.firstname,
        lastname: form.lastname,
        email: form.email,
        password: form.password,
      });

      toast({
        title: "User Updated",
        description: `User ${form.username} was updated successfully`,
      });

      onAgentUpdated();
      onOpenChange(false);
    } catch (error: any) {
      toast({
        title: "Update Failed",
        description: error.message || "Unable to update user",
        variant: "destructive",
      });
    }
  };

  return (
    <Dialog open={open} onOpenChange={onOpenChange}>
      <DialogContent>
        <DialogHeader>
          <DialogTitle>Edit User</DialogTitle>
        </DialogHeader>

        <div className="space-y-4">
          <div>
            <Label>Username (read-only)</Label>
            <Input value={form.username} disabled />
          </div>

          <div>
            <Label>First Name</Label>
            <Input
              value={form.firstname}
              onChange={(e) => handleChange("firstname", e.target.value)}
            />
          </div>

          <div>
            <Label>Last Name</Label>
            <Input
              value={form.lastname}
              onChange={(e) => handleChange("lastname", e.target.value)}
            />
          </div>

          <div>
            <Label>Email</Label>
            <Input
              value={form.email}
              onChange={(e) => handleChange("email", e.target.value)}
            />
          </div>

          <div>
            <Label>Password</Label>
            <Input
              type="text"
              value={form.password}
              onChange={(e) => handleChange("password", e.target.value)}
            />
          </div>
        </div>

        <DialogFooter>
          <Button variant="outline" onClick={() => onOpenChange(false)}>
            Cancel
          </Button>
          <Button onClick={handleSave}>Save Changes</Button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}
