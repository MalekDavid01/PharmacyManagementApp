import { useState } from "react";
import {
  Dialog,
  DialogContent,
  DialogHeader,
  DialogTitle,
} from "@/components/ui/dialog";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { useToast } from "@/hooks/use-toast";
import { authenticationAPI } from "@/lib/api";
import { useAuth } from "@/contexts/AuthContext";

export default function ChangePasswordDialog({
  open,
  onSuccess,
  usernamePrefill,
}) {
  const { toast } = useToast();
  const { user, setUser } = useAuth();

  // Username is passed in from the change-password-required flow
  const [username] = useState(usernamePrefill);
  const [oldPassword, setOldPassword] = useState("");
  const [newPassword, setNewPassword] = useState("");

  const handleSubmit = async () => {
    try {
      const response: ChangePasswordResponse =
        await authenticationAPI.changePasswordLogin(
          username,
          oldPassword,
          newPassword,
        );

      // Update user in AuthContext and sessionStorage
      setUser({
        ...user!,
        role: response.role,
        token: response.token,
        changePassword: response.changePassword,
      });

      toast({
        title: "Success",
        description: "Password changed successfully.",
      });

      onSuccess();
    } catch (err: any) {
      toast({
        title: "Error",
        description:
          err?.message || "Failed to change password. Please try again.",
        variant: "destructive",
      });
    }
  };

  return (
    <Dialog open={open}>
      <DialogContent>
        <DialogHeader>
          <DialogTitle>Change Password</DialogTitle>
        </DialogHeader>

        <div className="space-y-3">
          <Input placeholder="Username" value={username} disabled />

          <Input
            type="password"
            placeholder="Old Password"
            value={oldPassword}
            onChange={(e) => setOldPassword(e.target.value)}
          />

          <Input
            type="password"
            placeholder="New Password"
            value={newPassword}
            onChange={(e) => setNewPassword(e.target.value)}
          />

          <Button onClick={handleSubmit}>Submit</Button>
        </div>
      </DialogContent>
    </Dialog>
  );
}
