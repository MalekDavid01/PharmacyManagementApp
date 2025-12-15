export class APIError extends Error {
  constructor(
    message: string,
    public status?: number,
    public statusText?: string
  ) {
    super(message);
    this.name = 'APIError';
  }
}

// Updated apiRequest
export async function apiRequest<T>(
  endpoint: string,
  options: RequestInit = {}
): Promise<T> {
  try {
    // Get token from sessionStorage
    const storedUser = sessionStorage.getItem('user');
    const token = storedUser ? JSON.parse(storedUser).token : null;

    const response = await fetch(`/api${endpoint}`, {
      ...options,
      headers: {
        'Content-Type': 'application/json',
        ...(options.headers || {}),
        ...(token ? { Authorization: `Bearer ${token}` } : {}),
      },
    });

    if (!response.ok) {
      const errorText = await response.text().catch(() => 'Unknown error');
      throw new APIError(errorText || response.statusText, response.status, response.statusText);
    }

    try {
      return await response.json();
    } catch {
      return {} as T;
    }
  } catch (error) {
    if (error instanceof APIError) throw error;
    throw new APIError(
      'Unable to connect to server. Please check your network connection.',
      0,
      'Network Error'
    );
  }
}


// Helper to create API namespace with base path
function createAPI(basePath: string) {
  return <T>(endpoint: string, options?: RequestInit) =>
    apiRequest<T>(`${basePath}${endpoint}`, options);
}

// API namespaces
const userManagementAPI = createAPI('/usermanagement');
const patientManagementAPI = createAPI('/patientmanagement');
const prescriptionManagementAPI = createAPI('/prescriptionmanagement');
const medicationManagementAPI = createAPI('/medicationmanagement');
const prescriberManagementAPI = createAPI('/prescribermanagement');
const drugReportAPI = createAPI('/drugreportgeneration');
const authAPI = createAPI('/auth');

// User Management APIs
export const userAPI = {
  async createAgent(agentData: {
    firstName: string;
    lastName: string;
    email: string;
    userName: string;
  }) {
    return userManagementAPI('/createagent', {
      method: 'POST',
      body: JSON.stringify({
        username: agentData.userName,
        firstname: agentData.firstName,
        lastname: agentData.lastName,
        email: agentData.email
      }),
    });
  },

  async createPharmacist(pharmacistData: {
    firstName: string;
    lastName: string;
    email: string;
    userName: string;
  }) {
    return userManagementAPI('/createpharmacist', {
      method: 'POST',
      body: JSON.stringify({
        username: pharmacistData.userName,
        firstname: pharmacistData.firstName,
        lastname: pharmacistData.lastName,
        email: pharmacistData.email
      }),
    });
  },

  async getAgent(username: string) {
    return userManagementAPI(`/getagent/${username}`, {
      method: 'GET',
    });
  },

  async updateAgent(username: string, data: {
    firstname?: string;
    lastname?: string;
    email?: string;
    password?: string;
  }) {
    return userManagementAPI(`/updateagent/${username}`, {
      method: 'PATCH',
      body: JSON.stringify(data),
    });
  },

  async unregisterAgent(username: string) {
    return userManagementAPI(`/unregisteragent/${username}`, {
      method: 'PATCH',
    });
  },

  async getAllAgents() {
    return userManagementAPI('/getallagent', {
      method: 'GET',
    });
  },
};

// Patient Management APIs
export const patientAPI = {
  async registerPatient(data: {
    PHIN: string;
    firstName: string;
    lastName: string;
    gender: string;
    dateOfBirth: string;
    language: string;
    drugAllergiesOrIntolerances?: string[];
    currentPrescriptionMedications?: number[];
    PMIN?: string;
    address?: {
      street?: string;
      streetNumber?: number;
      unit?: number;
      city?: string;
      postalCode?: string;
    };
  }) {
    return patientManagementAPI('/registerpatient', {
      method: 'POST',
      body: JSON.stringify({
        PHIN: data.PHIN,
        patientInformation: data,
      }),
    });
  },

  async getPatient(phin: string) {
    return patientManagementAPI(`/getpatient/${phin}`, {
      method: 'GET',
    });
  },

  async getPatientExists(phin: string) {
    return patientManagementAPI(`/getpatientexists/${phin}`, {
      method: 'GET',
    });
  },

  async updatePatient(
    phin: string,
    data: {
      firstname?: string;
      lastname?: string;
      gender?: string;
      languagePreference?: string;
      drugAllergiesOrIntolerances?: string[];
      currentPrescriptionMedications?: number[];
      address?: {
        street?: string;
        streetNumber?: number;
        unit?: number;
        city?: string;
        postalCode?: string;
      };
      dateOfBirth?: string | Date; // accept string or Date
      pmin?: string;
    }
  ) {
    // Convert dateOfBirth to ISO 8601 string if provided
    const body = {
      ...data,
      dateOfBirth: data.dateOfBirth ? new Date(data.dateOfBirth).toISOString() : undefined,
    };

    return patientManagementAPI(`/updatepatient/${phin}`, {
      method: "PUT",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(body),
    });
  }
};

// Prescription Management APIs
export const prescriptionAPI = {
  async createPrescription(data: {
    patientPhin: number;
    drugId: number;
    drugName: string;
    drugStrength: string;
    drugQuantity: string;
    methodOfAdministration: string;
    frequencyOfAdministration: string;
    otherOptionalConsiderations?: string;
    refillableType: string;
    refillCount?: number;
    prescriptionStatus: string;
    prescriberLicenseNumber: number;
    prescriptionDate: string;
  }) {
    return prescriptionManagementAPI('/createprescription', {
      method: 'POST',
      body: JSON.stringify(data),
    });
  },

  async getAllPrescriptions(prescriptionstatus: string) {
    return prescriptionManagementAPI(`/prescriptions?status=${prescriptionstatus}`, {
      method: 'GET',
    });
  },

  async listPrescriptions(phin: string) {
    return prescriptionManagementAPI(`/listpatientprescriptions/${phin}`, {
      method: 'GET',
    });
  },

  async preparePrescription(prescriptionId: string, data: {
    lotNumber: string;
    expiryDate: string;
    operatingAgentUsername: string;
  }) {
    return prescriptionManagementAPI(`/prescriptions/${prescriptionId}/setprepared`, {
      method: 'PATCH',
      body: JSON.stringify({
        ...data,
      }),
    });
  },

  async verifyPrescription(prescriptionId: string, pharmacistusername: string) {
    return prescriptionManagementAPI(`/prescriptions/${prescriptionId}/setverified?pharmacistusername=${pharmacistusername}`, {
      method: 'PATCH',
    });
  },

  async retrievePrescription(prescriptionId: string, data: {
    retrievedBy: string;
  }) {
    return prescriptionManagementAPI(`/prescriptions/${prescriptionId}/setretrieved`, {
      method: 'PATCH',
      body: JSON.stringify({
        status: 'Retrieved',
        ...data,
      }),
    });
  },
};

// Medication Management APIs
export const medicationAPI = {
  async validateDIN(din: string) {
    const valid = await medicationManagementAPI<boolean>(`/validatedin?din=${din}`, {
      method: 'GET',
    });
    return { valid };
  },
};

// Prescriber Management APIs
export const prescriberAPI = {
  async validatePrescriber(npi: string) {
    const valid = await prescriberManagementAPI<boolean>(`/validateprescriber?npi=${npi}`, {
      method: 'GET',
    });
    return { valid };
  },
};

// Drug Report APIs
export const reportAPI = {
  async getDrugReport(din: string, startDate: string, endDate: string) {
    return drugReportAPI(
      `/getdrugreport?din=${din}&startdate=${startDate}&enddate=${endDate}`,
      {
        method: 'GET',
      }
    );
  },
};

export const authenticationAPI = {
  async changePasswordLogin(username: string, oldPassword: string, newPassword: string) {
    return authAPI(
      `/changepasswordlogin?username=${username}&oldpassword=${oldPassword}&newpassword=${newPassword}`,
      {
        method: 'POST',
      }
    );
  },
};
