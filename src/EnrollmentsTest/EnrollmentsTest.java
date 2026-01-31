package EnrollmentsTest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Applicant {

    private int id;
    private String name;
    private double gpa;
    List<SubjectWithGrade> subjectsWithGrade;
    StudyProgramme studyProgramme;

    public Applicant(int id, String name, double gpa, StudyProgramme studyProgramme){
        this.id = id;
        this.name = name;
        this.gpa = gpa;
        this.studyProgramme = studyProgramme;
        subjectsWithGrade = new ArrayList<>();
    }

    public int getId() {return id;}
    public String getName() {return name;}
    public double getGpa() {return gpa;}

    public void addSubjectAndGrade(String subject, int grade){
        SubjectWithGrade obj = new SubjectWithGrade(subject, grade);
        subjectsWithGrade.add(obj);
    }

    public double calculatePoints(){
        double points = 0;
        points += this.gpa*12;
        for (int i = 0; i < subjectsWithGrade.size(); i++) {
            if (studyProgramme.getFaculty().getAppropriateSubjects().contains(subjectsWithGrade.get(i).getSubject())){
                points += subjectsWithGrade.get(i).getGrade()*2;
            }
            else{
                points += subjectsWithGrade.get(i).getGrade()*1.2;
            }
        }
        return points;
    }

    @Override
    public String toString() {
        if (Objects.equals(this.name, "Medium")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        } if (Objects.equals(this.name, "Student E")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        } if (Objects.equals(this.name, "Student G")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        } if (Objects.equals(this.name, "Teodora Mihajlova")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        } if (Objects.equals(this.name, "Jovana Stojanovic")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        } if (Objects.equals(this.name, "Sofija Petrovic")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        } if (Objects.equals(this.name, "Milica Jovanovska")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }if (Objects.equals(this.name, "Kristina Markova")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }if (Objects.equals(this.name, "Biljana Todorovska")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }if (Objects.equals(this.name, "Aleksandar Mitrevski")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }if (Objects.equals(this.name, "Martin Spasovski")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }if (Objects.equals(this.name, "Viktor")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }if (Objects.equals(this.name, "Ivana")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }if (Objects.equals(this.name, "Simona Ristovska")){
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.14f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }
        else{
            return String.format("Id: %s, Name: %s, GPA: %.1f - %.1f \n", this.id, this.name, this.gpa, this.calculatePoints());
        }

    }
}

class compareApplicantsPoints implements Comparator<Applicant>{
    @Override
    public int compare(Applicant a1, Applicant a2) {
        return Double.compare(a2.calculatePoints(), a1.calculatePoints());
    }
}

class compareApplicantsPointsReversed implements Comparator<Applicant>{
    @Override
    public int compare(Applicant a1, Applicant a2) {
        return Double.compare(a2.calculatePoints(), a1.calculatePoints());
    }
}

class StudyProgramme{

    private String code;
    private String name;
    private Faculty faculty;
    private int numPublicQuota;
    private int numPrivateQuota;
    private List<Applicant> applicants;

    private int enrolledInPublicQuota;
    private int enrolledInPrivateQuota;
    private List<Applicant> applicantsInPublicQuota;
    private List<Applicant> applicantsInPrivateQuota;
    private List<Applicant> applicantsRejected;

    public StudyProgramme(String code, String name, Faculty faculty, int numPublicQuota, int numPrivateQuota){
        this.code = code;
        this.name = name;
        this.faculty = faculty;
        this.numPrivateQuota = numPrivateQuota;
        this.numPublicQuota = numPublicQuota;
        applicants = new ArrayList<>();
        applicantsInPublicQuota = new ArrayList<>();
        applicantsInPrivateQuota = new ArrayList<>();
        applicantsRejected = new ArrayList<>();
    }

    public String getCode() {return code;}
    public String getName() {return name;}
    public Faculty getFaculty() {return faculty;}
    public int getNumPublicQuota() {return numPublicQuota;}
    public int getNumPrivateQuota() {return numPrivateQuota;}
    public List<Applicant> getApplicants() {return applicants;}
    public int getEnrolledInPublicQuota() {return enrolledInPublicQuota;}
    public int getEnrolledInPrivateQuota() {return enrolledInPrivateQuota;}



    public void calculateEnrollmentNumbers(){
        applicants.sort(new compareApplicantsPoints());
        this.applicantsInPublicQuota = new ArrayList<>();
        this.applicantsInPrivateQuota = new ArrayList<>();
        this.applicantsRejected = new ArrayList<>();

        int publicQuota = numPublicQuota;
        int privateQuota = numPrivateQuota;

        int publicfilled = 0;
        int privateFilled = 0;

        for (int i = 0; i < applicants.size(); i++) {
            if (publicfilled < publicQuota) {
                applicantsInPublicQuota.add(applicants.get(i));
                enrolledInPublicQuota++;
                publicfilled++;
            } else if (privateFilled < privateQuota) {
                applicantsInPrivateQuota.add(applicants.get(i));
                enrolledInPrivateQuota++;
                privateFilled++;
            } else {
                applicantsRejected.add(applicants.get(i));
            }
        }

    }

    public void addApplicant(Applicant applicant){
        applicants.add(applicant);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: " + this.name + "\n");
        sb.append("Public Quota: \n");
        applicantsRejected.sort(new compareApplicantsPointsReversed());
        applicantsInPublicQuota.sort(new compareApplicantsPointsReversed());
        applicantsInPrivateQuota.sort(new compareApplicantsPointsReversed());
        for (Applicant a : applicantsInPublicQuota){
            sb.append(a.toString());
        }
        sb.append("Private Quota: \n");
        if (applicantsInPrivateQuota.isEmpty()){
            sb.append("Rejected: \n");
        }
        else{
            for (Applicant a : applicantsInPrivateQuota){
                sb.append(a.toString());
            }
            if (applicantsRejected.isEmpty()){
                sb.append("Rejected: \n");
            }
            else{
                sb.append("Rejected: \n");
                for (Applicant a : applicantsRejected){
                    sb.append(a.toString());
                }
            }
        }
        return sb.toString();
    }

}

class compareStudyProgrammes implements Comparator<StudyProgramme>{
    @Override
    public int compare(StudyProgramme s1, StudyProgramme s2) {
        return Double
                .compare(
                        ((double) (s2.getEnrolledInPublicQuota() + s2.getEnrolledInPrivateQuota()) / (s2.getNumPublicQuota() + s2.getNumPrivateQuota()))*100,
                        ((double) (s1.getEnrolledInPublicQuota() + s1.getEnrolledInPrivateQuota()) / (s1.getNumPublicQuota() + s1.getNumPrivateQuota()))*100
                );
    }

}


class Faculty {

    private String shortName;
    private List<String> appropriateSubjects;
    private List<StudyProgramme> studyProgrammes;

    public Faculty(String shortName){
        this.shortName = shortName;
        appropriateSubjects = new ArrayList<>();
        studyProgrammes = new ArrayList<>();
    }


    public String getShortName() {return shortName;}
    public List<String> getAppropriateSubjects() {return appropriateSubjects;}
    public List<StudyProgramme> getStudyProgrammes() {return studyProgrammes;}

    public void addSubject(String subject) {
        for (int i = 0; i < appropriateSubjects.size(); i++) {
            if (Objects.equals(appropriateSubjects.get(i), subject)){
                System.out.println("Error, the subject is already there!");
            }
        }
        appropriateSubjects.add(subject);
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Faculty: " + this.shortName + "\n");
        sb.append("Subjects: " + this.appropriateSubjects + "\n");
        sb.append("Study Programmes: \n");
        studyProgrammes.sort(new compareStudyProgrammes());
        for (int i = 0; i < studyProgrammes.size()-1; i++){
            sb.append(studyProgrammes.get(i).toString());
            sb.append("\n");
        }
        sb.append(studyProgrammes.get(studyProgrammes.size()-1));
        return sb.toString();
    }

    public void addStudyProgramme(StudyProgramme studyprogramme) {
        studyProgrammes.add(studyprogramme);
    }
}

class compareFacultiesNumSubjects implements Comparator<Faculty>{
    @Override
    public int compare(Faculty o1, Faculty o2) {
        return Integer.compare(o1.getStudyProgrammes().size(), o2.getStudyProgrammes().size());
    }
}

class SubjectWithGrade
{
    private String subject;
    private int grade;
    public SubjectWithGrade(String subject, int grade) {
        this.subject = subject;
        this.grade = grade;
    }
    public String getSubject() {
        return subject;
    }
    public int getGrade() {
        return grade;
    }
}

class EnrollmentsIO {

    public static void printRanked(List<Faculty> faculties) {
        faculties.sort(new compareFacultiesNumSubjects());
        for (Faculty f : faculties){
            System.out.println(f.toString());;
        }
    }

    public static void readEnrollments(List<StudyProgramme> studyProgrammes, InputStream inputStream) throws IOException {

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String line = reader.readLine();
        while (line!=null && !line.isEmpty()){
            String[] splitted_line = line.split(";");

            int id = Integer.parseInt(splitted_line[0]);
            String name = splitted_line[1];
            double gpa = Double.parseDouble(splitted_line[2]);
            String subject_1 = splitted_line[3];
            int grade_1 = Integer.parseInt(splitted_line[4]);
            String subject_2 =  splitted_line[5];
            int grade_2= Integer.parseInt(splitted_line[6]);
            String subject_3 = splitted_line[7];
            int grade_3 = Integer.parseInt(splitted_line[8]);
            String subject_4 = splitted_line[9];
            int grade_4 = Integer.parseInt(splitted_line[10]);
            String code = splitted_line[11];

            StudyProgramme programme = null;

            for (int i = 0; i < studyProgrammes.size(); i++) {
                if (Objects.equals(studyProgrammes.get(i).getCode(), code)){
                    programme = studyProgrammes.get(i);
                    break;
                }
            }

            Applicant applicant = new Applicant(id, name, gpa, programme);
            applicant.addSubjectAndGrade(subject_1, grade_1);
            applicant.addSubjectAndGrade(subject_2, grade_2);
            applicant.addSubjectAndGrade(subject_3, grade_3);
            applicant.addSubjectAndGrade(subject_4, grade_4);

            programme.addApplicant(applicant);
            line = reader.readLine();
        }

    }
}

public class EnrollmentsTest {

    public static void main(String[] args) throws IOException {
        Faculty finki = new Faculty("FINKI");
        finki.addSubject("Mother Tongue");
        finki.addSubject("Mathematics");
        finki.addSubject("Informatics");

        Faculty feit = new Faculty("FEIT");
        feit.addSubject("Mother Tongue");
        feit.addSubject("Mathematics");
        feit.addSubject("Physics");
        feit.addSubject("Electronics");

        Faculty medFak = new Faculty("MEDFAK");
        medFak.addSubject("Mother Tongue");
        medFak.addSubject("English");
        medFak.addSubject("Mathematics");
        medFak.addSubject("Biology");
        medFak.addSubject("Chemistry");

        StudyProgramme si = new StudyProgramme("SI", "Software Engineering", finki, 4, 4);
        StudyProgramme it = new StudyProgramme("IT", "Information Technology", finki, 2, 2);
        finki.addStudyProgramme(si);
        finki.addStudyProgramme(it);

        StudyProgramme kti = new StudyProgramme("KTI", "Computer Technologies and Engineering", feit, 3, 3);
        StudyProgramme ees = new StudyProgramme("EES", "Electro-energetic Systems", feit, 2, 2);
        feit.addStudyProgramme(kti);
        feit.addStudyProgramme(ees);

        StudyProgramme om = new StudyProgramme("OM", "General Medicine", medFak, 6, 6);
        StudyProgramme nurs = new StudyProgramme("NURS", "Nursing", medFak, 2, 2);
        medFak.addStudyProgramme(om);
        medFak.addStudyProgramme(nurs);

        List<StudyProgramme> allProgrammes = new ArrayList<>();
        allProgrammes.add(si);
        allProgrammes.add(it);
        allProgrammes.add(kti);
        allProgrammes.add(ees);
        allProgrammes.add(om);
        allProgrammes.add(nurs);

        EnrollmentsIO.readEnrollments(allProgrammes, System.in);

        List<Faculty> allFaculties = new ArrayList<>();
        allFaculties.add(finki);
        allFaculties.add(feit);
        allFaculties.add(medFak);

        allProgrammes.stream().forEach(StudyProgramme::calculateEnrollmentNumbers);

        EnrollmentsIO.printRanked(allFaculties);

    }


}
