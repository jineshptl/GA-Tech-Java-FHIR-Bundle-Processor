package edu.gatech.hapifhir;

import org.hl7.fhir.r4.model.Bundle;
import org.hl7.fhir.r4.model.Patient;

import java.util.ArrayList;

public class BundleHandler {

    public BundleHandler() { }

    public String navigateBundle(Bundle bundle, String link) {

        // START STUDENT CODE HERE
        for (Bundle.BundleLinkComponent bundleLink : bundle.getLink()) {
            if (bundleLink.getRelation().equals(link)) {
                return bundleLink.getUrl();
            }
        }
        // END STUDENT CODE HERE

        return "-1"; // Returning empty string so starter code compiles.
    }

    public ArrayList<Patient> getListOfDeceasedPatients(Bundle bundle) {
        ArrayList<Patient> patientArrayList = new ArrayList<>();

        // START STUDENT CODE HERE
        for (Bundle.BundleEntryComponent entry : bundle.getEntry()) {
            if (entry.getResource() instanceof Patient) {
                Patient patient = (Patient) entry.getResource();

                // Check if "deceased" is present and true
                if (patient.hasDeceased() && patient.getDeceasedBooleanType().getValue()) {
                    patientArrayList.add(patient);
                }
            }
        }
        // END STUDENT CODE HERE

        return patientArrayList; //
    }
}
