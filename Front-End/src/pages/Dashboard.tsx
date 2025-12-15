import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { FileText, Users, UserCog, BarChart3} from "lucide-react";
import { Link } from "react-router-dom";
import { useAuth } from "@/contexts/AuthContext";
import ChangePasswordDialog from "@/components/users/ChangePasswordDialog";
import { useState, useEffect } from "react";

const modules = [
  {
    title: "Prescriptions",
    description: "Manage prescriptions, prepare and verify fills",
    icon: FileText,
    href: "/prescriptions",
    color: "text-primary",
    bgColor: "bg-primary/10",
  },
  {
    title: "Patients",
    description: "Register and manage patient information",
    icon: Users,
    href: "/patients",
    color: "text-secondary",
    bgColor: "bg-secondary/10",
  },
  {
    title: "User Management",
    description: "Manage pharmacy agents and staff",
    icon: UserCog,
    href: "/users",
    color: "text-warning",
    bgColor: "bg-warning/10",
  },
  {
    title: "Drug Reports",
    description: "Generate and view drug usage reports",
    icon: BarChart3,
    href: "/reports",
    color: "text-destructive",
    bgColor: "bg-destructive/10",
  },
];

export default function Dashboard() {
  const { user } = useAuth();
  const [showChangePassword, setShowChangePassword] = useState(false);

  useEffect(() => {
    if (user?.changePassword) {
      setShowChangePassword(true);
    }
  }, [user]);

  // Filter modules based on user role
  const filteredModules = modules.filter(module => {
    if (!user) return false;

    if (user.role === 'ROLE_ADMINISTRATOR') {
      // Admins only see User Management
      return module.href === '/users';
    } else if (user.role === 'ROLE_PHARMACIST') {
      // Pharmacists see everything except User Management
      return module.href !== '/users';
    } else if (user.role === 'ROLE_AGENT') {
      // Assistants only see Medications and Prescriptions
      return module.href === '/prescriptions';
    }
    return false;
  });

  return (
    <div className="space-y-8">

      <ChangePasswordDialog
        open={showChangePassword}
        usernamePrefill={user?.username}
        onSuccess={() => setShowChangePassword(false)}
      />


      <div>
        <h1 className="text-3xl font-bold tracking-tight">Dashboard</h1>
        <p className="text-muted-foreground mt-2">
          Welcome to Umelaphi Yaodian Pharmacy Management System
        </p>
      </div>

      <div>
        <h2 className="text-xl font-semibold mb-4">System Modules</h2>
        <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
          {filteredModules.map((module) => (
            <Card key={module.title} className="hover:shadow-lg transition-shadow">
              <CardHeader>
                <div className={`w-12 h-12 rounded-lg ${module.bgColor} flex items-center justify-center mb-4`}>
                  <module.icon className={`h-6 w-6 ${module.color}`} />
                </div>
                <CardTitle>{module.title}</CardTitle>
                <CardDescription>{module.description}</CardDescription>
              </CardHeader>
              <CardContent>
                <Link to={module.href}>
                  <Button className="w-full">Access Module</Button>
                </Link>
              </CardContent>
            </Card>
          ))}
        </div>
      </div>
    </div>
  );
}
