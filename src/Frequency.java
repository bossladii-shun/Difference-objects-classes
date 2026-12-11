
class SoundFrequency
{
    private String name;                    // Declare the frequency's name
    private double frequency;               // Declare the frequency in hertz
    private int duration;                   // Declare the duration in minutes
    private String instrument;              // Declare the instrument used


    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    // The constructor initializes the individual attributes of
    // each object when it is instantiated from the class.

    public SoundFrequency(String name, double frequency,
                          int duration, String instrument)
    {
        this.name = name;                   // Initialize the object's name
        this.frequency = frequency;         // Initialize the object's frequency
        this.duration = duration;           // Initialize the object's duration
        this.instrument = instrument;       // Initialize the object's instrument
    }


    // ============================================================
    // INSTANCE METHODS
    // ============================================================

    // This method displays the individual attributes of an object.
    // All SoundFrequency objects share this method definition,
    // but each object displays its own individual attribute values.

    public void displayDetails()
    {
        System.out.println("\033[1;92mNAME: \033[0m" + name);                    // Display name
        System.out.println("\033[1;92mFREQUENCY:\033[0m " + frequency + " Hz"); // Display frequency
        System.out.println("\033[1;92mDURATION:\033[0m " + duration + " min");  // Display duration
        System.out.println("\033[1;92mINSTRUMENT:\033[0m " + instrument);       // Display instrument
    }


    // This method simulates a behavior that each object can perform.

    public void startSession()
    {
        System.out.println("\033[94mStarting " + name + " session.\033[0m");   // Simulate session
    }


    // This method demonstrates that an object's individual state
    // can be modified without changing the class or other objects.

    public void setDuration(int duration)
    {
        this.duration = duration;                              // Update object duration
    }


    // This method retrieves the duration of an individual object.

    public int getDuration()
    {
        return duration;                                       // Return object duration
    }
}


// ================================================================
// MAIN CLASS
// ================================================================

// The Frequency class contains the main method, which serves as the
// entry point for the execution of the Java application.

public class Frequency
{
    public static void main(String[] args)
    {
        // ========================================================
        // OBJECT INSTANTIATION
        // ========================================================

        // Unlike a class, an object is an individual instance
        // that possesses its own identity and attribute values.
        // The new keyword creates an instance of the class.

        SoundFrequency soundOne = new SoundFrequency(
                "Grounding", 396.0, 10, "Singing Bowl");             // Instantiate object 1

        SoundFrequency soundTwo = new SoundFrequency(
                "Harmony", 528.0, 15, "Tuning Fork");                // Instantiate object 2

        SoundFrequency soundThree = new SoundFrequency(
                "Reflection", 741.0, 20, "Synthesizer");             // Instantiate object 3


        // ========================================================
        // DISPLAY PROGRAM HEADING
        // ========================================================

        System.out.println("\033[93m========================================");
        System.out.println("   \033[33mCLASSES AND OBJECTS DEMONSTRATION\033[93m");
        System.out.println("========================================\033[0m");

        System.out.println("\n\033[91mCLASS:\033[0m SoundFrequency");
        System.out.println("\033[91mNUMBER OF OBJECTS INSTANTIATED:\033[0m 3");


        // ========================================================
        // DISPLAY THE FIRST OBJECT
        // ========================================================

        System.out.println("\n\033[91mOBJECT 1:\033[0m soundOne");              // Identify first object
        System.out.println("\033[93m----------------------------------------\033[0m");

        soundOne.displayDetails();                              // Display object attributes
        soundOne.startSession();                                // Invoke object behavior


        // ========================================================
        // DISPLAY THE SECOND OBJECT
        // ========================================================

        System.out.println("\n\033[91mOBJECT 2:\033[0m soundTwo");              // Identify second object
        System.out.println("\033[93m----------------------------------------\033[0m");

        soundTwo.displayDetails();                              // Display object attributes
        soundTwo.startSession();                                // Invoke object behavior


        // ========================================================
        // DISPLAY THE THIRD OBJECT
        // ========================================================

        System.out.println("\n\033[91mOBJECT 3:\033[0m soundThree");            // Identify third object
        System.out.println("\033[93m----------------------------------------\033[0m");

        soundThree.displayDetails();                            // Display object attributes
        soundThree.startSession();                              // Invoke object behavior


        // ========================================================
        // DEMONSTRATE INDEPENDENT OBJECT STATES
        // ========================================================

        // Although all three objects originate from the same class,
        // each object maintains its own independent attribute values.
        // Modifying one object does not modify the other objects.

        System.out.println("\n\033[93m========================================");
        System.out.println("   DEMONSTRATING OBJECT INDEPENDENCE");
        System.out.println("========================================\033[0m");

        System.out.println("\n\033[1;3;91mORIGINAL SESSION DURATIONS:\033[0m");

        System.out.println("\033[1;92mObject 1:\033[0m " + soundOne.getDuration()
                + " minutes");                       // Retrieve first duration

        System.out.println("\033[1;92mObject 2:\033[0m " + soundTwo.getDuration()
                + " minutes");                       // Retrieve second duration

        System.out.println("\033[1;92mObject 3:\033[0m " + soundThree.getDuration()
                + " minutes");                       // Retrieve third duration


        soundOne.setDuration(30);                               // Modify only object 1


        System.out.println("\n\033[1;3;91mUPDATED SESSION DURATIONS:\033[0m");

        System.out.println("\033[1;92mObject 1:\033[0m " + soundOne.getDuration()
                + " minutes");                       // Display modified duration

        System.out.println("\033[1;92mObject 2:\033[0m " + soundTwo.getDuration()
                + " minutes");                       // Display unchanged duration

        System.out.println("\033[1;92mObject 3:\033[0m " + soundThree.getDuration()
                + " minutes");                       // Display unchanged duration


        // ========================================================
        // CONCEPTUAL DIFFERENCES
        // ========================================================

        System.out.println("\n\033[93m========================================\033[91m");
        System.out.println("\033[1;107m             CONCLUSION                 \033[0m");
        System.out.println("\033[93m========================================\033[31m");

        System.out.println("A class defines attributes and behaviors.");
        System.out.println("An object is an individual instance of a class.");
        System.out.println("Multiple objects can originate from one class.");
        System.out.println("Each object maintains its own individual state.");
        System.out.println("Modifying one object's state does not modify");
        System.out.println("the other objects in this demonstration.");
    }
}