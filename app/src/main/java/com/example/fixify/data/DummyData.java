package com.example.fixify.data;

import com.example.fixify.models.Booking;
import com.example.fixify.models.BookingStatus;
import com.example.fixify.models.JobRequest;
import com.example.fixify.models.PortfolioItem;
import com.example.fixify.models.User;
import com.example.fixify.models.ChatMessage;
import com.example.fixify.models.Review;
import com.example.fixify.models.UserRole;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DummyData {

    private static User currentUser;

    private static List<User> providers = new ArrayList<>();
    private static List<JobRequest> providerJobRequests = new ArrayList<>();
    private static List<ChatMessage> chatMessages = new ArrayList<>();
    private static List<PortfolioItem> portfolioItems = new ArrayList<>();
    private static List<Review> reviews = new ArrayList<>();
    private static List<JobRequest> jobRequests = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();

    static {
        // Initialize current user as a provider
        currentUser = new User(
                "provider_current",
                "John",
                "Provider",
                "provider@example.com",
                "password123",
                "09171234567",
                "Manila",
                UserRole.PROVIDER,
                "https://example.com/provider_avatar.jpg",
                Arrays.asList("Plumbing", "Electrical", "General Repair")
        );

        // Add providers
        providers.add(new User(
                "provider_1",
                "Franz",
                "Bin Laden",
                "Franz@example.com",
                "password123",
                "09171234567",
                "Manila",
                UserRole.PROVIDER,
                "https://example.com/avatar1.jpg",
                Arrays.asList("Plumbing", "Pipe Repair", "Leak Fix")
        ));

        providers.add(new User(
                "provider_2",
                "Carlo",
                "Stalin",
                "Carlo@example.com",
                "password456",
                "09987654321",
                "Quezon City",
                UserRole.PROVIDER,
                "https://example.com/avatar2.jpg",
                Arrays.asList("Electrical", "Wiring", "Light Installation")
        ));

        providers.add(new User(
                "provider_3",
                "Robb",
                "Amin",
                "Robb@example.com",
                "password789",
                "09111222333",
                "Makati",
                UserRole.PROVIDER,
                "https://example.com/avatar3.jpg",
                Arrays.asList("Aircon", "Cleaning", "Repair")
        ));

        providers.add(new User(
                "provider_4",
                "James",
                "Jung-il",
                "James@example.com",
                "password101",
                "09222333444",
                "Pasig",
                UserRole.PROVIDER,
                "https://example.com/avatar4.jpg",
                Arrays.asList("Dance", "Choreography", "Teaching")
        ));

        providers.add(new User(
                "provider_5",
                "David",
                "Heidler",
                "david@example.com",
                "password202",
                "09333444555",
                "Taguig",
                UserRole.PROVIDER,
                "https://example.com/avatar5.jpg",
                Arrays.asList("Carpentry", "Furniture", "Wood Repair")
        ));

        providers.add(new User(
                "provider_6",
                "Jerome",
                "Akhundzada",
                "Jerome@example.com",
                "password303",
                "09444555666",
                "Ozamiz City",
                UserRole.PROVIDER,
                "https://example.com/avatar6.jpg",
                Arrays.asList("Painting", "Wall Painting", "Portrait")
        ));

        // Add current user to providers list
        providers.add(currentUser);

//------------------------------------ end of provider data --------------------------------------//

        // Job Requests - Provider specific job requests
        providerJobRequests.add(new JobRequest(
                "1",
                "Fix Leaky Faucet",
                "Kitchen faucet is leaking badly, needs immediate repair",
                "$75",
                "123 Main St, Manila",
                "Plumbing",
                "1 hour ago"
        ));

        providerJobRequests.add(new JobRequest(
                "2",
                "Install Light Fixture",
                "Need new ceiling light installed in living room",
                "$120",
                "456 Oak Ave, Quezon City",
                "Electrical",
                "3 hours ago"
        ));

        providerJobRequests.add(new JobRequest(
                "3",
                "Aircon Cleaning",
                "Annual maintenance for 2 split-type aircons",
                "$150",
                "789 Elm St, Makati",
                "Aircon",
                "5 hours ago"
        ));

        // Set status for provider job requests
        providerJobRequests.get(0).setStatus("Pending");
        providerJobRequests.get(1).setStatus("In Progress");
        providerJobRequests.get(2).setStatus("Accepted");

        // Public job requests (for provider home screen)
        jobRequests.addAll(providerJobRequests);

        JobRequest job4 = new JobRequest(
                "4",
                "Paint Living Room",
                "Need walls painted in neutral color",
                "$200",
                "321 Pine Rd, Pasig",
                "Painting",
                "1 day ago"
        );
        job4.setStatus("Completed");
        jobRequests.add(job4);

        JobRequest job5 = new JobRequest(
                "5",
                "Fix Door Lock",
                "Main door lock is broken and won't open properly",
                "$80",
                "654 Maple Dr, Taguig",
                "Locksmith",
                "2 days ago"
        );
        job5.setStatus("Pending");
        jobRequests.add(job5);

//---------------------------------- end of job req ----------------------------------------------//

        // BOOKINGS DATA
        bookings.add(new Booking(
                "booking_1",
                "Plumbing",
                "Franz Bin Laden",
                "Pipe Repair",
                "2025-11-05",
                "10:00 AM",
                BookingStatus.PENDING,
                "$75"
        ));

        bookings.add(new Booking(
                "booking_2",
                "Electrical",
                "Carlo Stalin",
                "Install Light Fixture",
                "2025-11-06",
                "2:00 PM",
                BookingStatus.ACCEPTED,
                "$120"
        ));

        bookings.add(new Booking(
                "booking_3",
                "Aircon Cleaning",
                "Robb Amin",
                "Aircon Cleaning",
                "2025-11-01",
                "9:00 AM",
                BookingStatus.ACCEPTED,
                "$150"
        ));

        bookings.add(new Booking(
                "booking_4",
                "Dance",
                "James Jung-il",
                "Teaching",
                "2025-10-28",
                "8:00 AM",
                BookingStatus.COMPLETED,
                "$200"
        ));

        bookings.add(new Booking(
                "booking_5",
                "Carpentry",
                "David Heidler",
                "Carpentry",
                "2025-10-30",
                "3:00 PM",
                BookingStatus.CANCELLED,
                "$80"
        ));

        bookings.add(new Booking(
                "booking_6",
                "Painting",
                "Jerome Akhundzada",
                "Painting",
                "2025-11-11",
                "11:00 AM",
                BookingStatus.ACCEPTED,
                "$1100"
        ));

//------------------------------------- end of bookings data -------------------------------------//

        // CHAT MESSAGES DATA
        chatMessages.add(new ChatMessage(
                "msg_1",
                "provider_1",
                "Hi! I saw your request for faucet repair. I can help you with that.",
                "2025-10-30 10:00 AM",
                false
        ));

        chatMessages.add(new ChatMessage(
                "msg_2",
                "provider_1",
                "Sure! What time works best for you?",
                "2025-10-30 10:02 AM",
                true
        ));

        chatMessages.add(new ChatMessage(
                "msg_3",
                "provider_1",
                "How about tomorrow at 10 AM?",
                "2025-10-30 10:03 AM",
                false
        ));

        chatMessages.add(new ChatMessage(
                "msg_4",
                "provider_1",
                "Perfect! I'll be there. See you tomorrow!",
                "2025-10-30 10:05 AM",
                true
        ));

        chatMessages.add(new ChatMessage(
                "msg_5",
                "provider_2",
                "Hello! I'm interested in your light installation job.",
                "2025-10-30 2:15 PM",
                false
        ));

        chatMessages.add(new ChatMessage(
                "msg_6",
                "provider_2",
                "Great! Yes, I'm available. What's your address?",
                "2025-10-30 2:20 PM",
                true
        ));

        chatMessages.add(new ChatMessage(
                "msg_7",
                "provider_2",
                "456 Oak Ave, Quezon City",
                "2025-10-30 2:22 PM",
                false
        ));

        chatMessages.add(new ChatMessage(
                "msg_8",
                "provider_2",
                "Got it! I'll arrive at 2 PM tomorrow.",
                "2025-10-30 2:25 PM",
                true
        ));

        chatMessages.add(new ChatMessage(
                "msg_9",
                "provider_3",
                "Hi! Your aircon cleaning is scheduled for Nov 1. Still good?",
                "2025-10-31 9:00 AM",
                false
        ));

        chatMessages.add(new ChatMessage(
                "msg_10",
                "provider_3",
                "Yes, still good! See you at 9 AM.",
                "2025-10-31 9:15 AM",
                true
        ));

//-----------------------------------------chat messages history ---------------------------------//

        // Portfolio Items
        portfolioItems.add(new PortfolioItem(
                "port_1",
                "Kitchen Renovation",
                "Complete kitchen sink and pipe replacement",
                "provider_1",
                ""  // Image URI - empty for now, will be added later
        ));

        portfolioItems.add(new PortfolioItem(
                "port_2",
                "Light Installation",
                "Modern LED ceiling lights installed in 3-bedroom condo",
                "provider_2",
                ""
        ));

        portfolioItems.add(new PortfolioItem(
                "port_3",
                "Bathroom Repair",
                "Fixed leaking pipes and replaced fixtures",
                "provider_1",
                ""
        ));

        portfolioItems.add(new PortfolioItem(
                "port_4",
                "Electrical Wiring",
                "Complete rewiring of old house electrical system",
                "provider_2",
                ""
        ));

        portfolioItems.add(new PortfolioItem(
                "port_5",
                "Aircon Maintenance",
                "Serviced 5 aircon units in commercial building",
                "provider_3",
                ""
        ));

        portfolioItems.add(new PortfolioItem(
                "port_6",
                "Furniture Assembly",
                "Custom wardrobe and bed frame installation",
                "provider_5",
                ""
        ));

        portfolioItems.add(new PortfolioItem(
                "port_7",
                "House Painting",
                "Exterior and interior painting of 2-story house",
                "provider_6",
                ""
        ));

        portfolioItems.add(new PortfolioItem(
                "port_8",
                "Dance",
                "Complete a dance lesson",
                "provider_4",
                ""
        ));


        reviews.add(new Review(
                "rev_1",
                "Maria Santos",
                5.0f,
                "Excellent work! Very professional and finished on time.",
                "2025-10-28",
                "https://example.com/client1.jpg"
        ));

        reviews.add(new Review(
                "rev_2",
                "Juan Dela Cruz",
                4.5f,
                "Great service, but arrived 15 minutes late. Otherwise perfect!",
                "2025-10-27",
                "https://example.com/client2.jpg"
        ));

        reviews.add(new Review(
                "rev_3",
                "Anna Reyes",
                5.0f,
                "Highly recommended! Very skilled and friendly.",
                "2025-10-26",
                "https://example.com/client3.jpg"
        ));

        reviews.add(new Review(
                "rev_4",
                "Pedro Garcia",
                4.0f,
                "Good work, reasonable price. Would hire again.",
                "2025-10-25",
                "https://example.com/client4.jpg"
        ));

        reviews.add(new Review(
                "rev_5",
                "Lisa Tan",
                3.5f,
                "Work was okay, but communication could be better.",
                "2025-10-24",
                "https://example.com/client5.jpg"
        ));

        reviews.add(new Review(
                "rev_6",
                "Michael Lim",
                5.0f,
                "Amazing service! Will definitely hire again.",
                "2025-10-29",
                "https://example.com/client6.jpg"
        ));
    }

    //-------------------------------------------end for reviews -------------------------------------//

    // Get current logged-in user
    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static List<User> getProviders() {
        return providers;
    }

    public static List<JobRequest> getProviderJobRequests() {
        return providerJobRequests;
    }

    public static List<JobRequest> getJobRequests() {
        return jobRequests;
    }

    public static List<ChatMessage> getChatMessages() {
        return chatMessages;
    }

    public static List<PortfolioItem> getPortfolioItems() {
        return portfolioItems;
    }

    public static List<Review> getReviews() {
        return reviews;
    }

    public static List<Booking> getClientBookings() {
        return bookings;
    }

    // Get public job requests for provider home screen
    public static List<JobRequest> getPublicJobRequests() {
        List<JobRequest> publicJobs = new ArrayList<>();

        JobRequest job1 = new JobRequest();
        job1.setId("job_1");
        job1.setTitle("Fix Kitchen Sink");
        job1.setDescription("Leaking faucet needs immediate repair");
        job1.setBudget("₱1,500 - ₱2,000");
        job1.setLocation("Makati City");
        job1.setCategory("Plumbing");
        job1.setPostedTime("2 hours ago");
        job1.setClientId("client_1");
        job1.setClientName("Maria Santos");
        publicJobs.add(job1);

        JobRequest job2 = new JobRequest();
        job2.setId("job_2");
        job2.setTitle("House Cleaning Service");
        job2.setDescription("Need deep cleaning for 3-bedroom house");
        job2.setBudget("₱2,500 - ₱3,000");
        job2.setLocation("Quezon City");
        job2.setCategory("Cleaning");
        job2.setPostedTime("5 hours ago");
        job2.setClientId("client_2");
        job2.setClientName("Juan Dela Cruz");
        publicJobs.add(job2);

        JobRequest job3 = new JobRequest();
        job3.setId("job_3");
        job3.setTitle("Electrical Wiring Repair");
        job3.setDescription("Need electrician to fix faulty wiring in living room");
        job3.setBudget("₱3,000 - ₱4,000");
        job3.setLocation("Pasig City");
        job3.setCategory("Electrical");
        job3.setPostedTime("1 day ago");
        job3.setClientId("client_3");
        job3.setClientName("Anna Reyes");
        publicJobs.add(job3);

        JobRequest job4 = new JobRequest();
        job4.setId("job_4");
        job4.setTitle("Garden Landscaping");
        job4.setDescription("Need landscaping for small backyard garden");
        job4.setBudget("₱5,000 - ₱7,000");
        job4.setLocation("Taguig City");
        job4.setCategory("Landscaping");
        job4.setPostedTime("3 hours ago");
        job4.setClientId("client_4");
        job4.setClientName("Pedro Garcia");
        publicJobs.add(job4);

        JobRequest job5 = new JobRequest();
        job5.setId("job_5");
        job5.setTitle("Aircon Repair & Maintenance");
        job5.setDescription("2 units need cleaning and repair");
        job5.setBudget("₱2,000 - ₱3,500");
        job5.setLocation("Mandaluyong City");
        job5.setCategory("Aircon");
        job5.setPostedTime("6 hours ago");
        job5.setClientId("client_5");
        job5.setClientName("Lisa Tan");
        publicJobs.add(job5);

        return publicJobs;
    }
    // Get bookings specifically for providers
    public static List<Booking> getProviderBookingsActivity() {
        List<Booking> providerBookings = new ArrayList<>();

        // Create provider-specific bookings
        providerBookings.add(new Booking(
                "provider_booking_1",
                "Plumbing",
                "Maria Santos",
                "Fix Leaky Kitchen Faucet",
                "2025-11-05",
                "10:00 AM",
                BookingStatus.ACCEPTED,
                "₱1,500"
        ));

        providerBookings.add(new Booking(
                "provider_booking_2",
                "Electrical",
                "Juan Dela Cruz",
                "Install Light Fixtures",
                "2025-11-06",
                "2:00 PM",
                BookingStatus.IN_PROGRESS,
                "₱3,000"
        ));

        providerBookings.add(new Booking(
                "provider_booking_3",
                "Painting",
                "Anna Reyes",
                "Paint Living Room Walls",
                "2025-11-01",
                "9:00 AM",
                BookingStatus.COMPLETED,
                "₱4,500"
        ));

        providerBookings.add(new Booking(
                "provider_booking_4",
                "Aircon",
                "Pedro Garcia",
                "Aircon Cleaning & Maintenance",
                "2025-11-07",
                "11:00 AM",
                BookingStatus.PENDING,
                "₱2,000"
        ));

        providerBookings.add(new Booking(
                "provider_booking_5",
                "Carpentry",
                "Lisa Tan",
                "Furniture Assembly",
                "2025-11-08",
                "3:00 PM",
                BookingStatus.ACCEPTED,
                "₱2,500"
        ));

        return providerBookings;
    }

    // Get jobs accepted by current provider
    public static List<JobRequest> getMyAcceptedJobs() {
        List<JobRequest> myJobs = new ArrayList<>();

        JobRequest job1 = new JobRequest();
        job1.setId("my_job_1");
        job1.setTitle("Kitchen Sink Repair");
        job1.setDescription("Fix leaking kitchen sink");
        job1.setBudget("₱1,500");
        job1.setLocation("Makati City");
        job1.setPostedTime("Accepted 2 days ago");
        job1.setStatus("In Progress");
        job1.setClientId("client_1");
        job1.setClientName("Maria Santos");
        myJobs.add(job1);

        JobRequest job2 = new JobRequest();
        job2.setId("my_job_2");
        job2.setTitle("Bathroom Deep Cleaning");
        job2.setDescription("Deep clean 2 bathrooms");
        job2.setBudget("₱2,000");
        job2.setLocation("Quezon City");
        job2.setPostedTime("Accepted yesterday");
        job2.setStatus("Scheduled");
        job2.setClientId("client_2");
        job2.setClientName("Juan Dela Cruz");
        myJobs.add(job2);

        JobRequest job3 = new JobRequest();
        job3.setId("my_job_3");
        job3.setTitle("Living Room Painting");
        job3.setDescription("Paint living room walls");
        job3.setBudget("₱4,500");
        job3.setLocation("Pasig City");
        job3.setPostedTime("Accepted 1 week ago");
        job3.setStatus("Scheduled for tomorrow");
        job3.setClientId("client_3");
        job3.setClientName("Anna Reyes");
        myJobs.add(job3);

        return myJobs;
    }

    // Get all providers
    public static List<User> getAllProviders() {
        return providers;
    }

    // Method para maget natin yung messages sa specific naprovider
    public static List<ChatMessage> getMessagesForProvider(String providerId) {
        List<ChatMessage> filtered = new ArrayList<>();
        for (ChatMessage msg : chatMessages) {
            if (msg.getSenderId().equals(providerId)) {
                filtered.add(msg);
            }
        }
        return filtered;
    }

    // par sa specific provider by ID
    public static User getProviderById(String providerId) {
        for (User provider : providers) {
            if (provider.getUserId().equals(providerId)) {
                return provider;
            }
        }
        return null;
    }


    public static List<PortfolioItem> getPortfolioItemsForProvider(String providerId) {
        List<PortfolioItem> providerPortfolio = new ArrayList<>();
        for (PortfolioItem item : portfolioItems) {
            if (item.getProviderId().equals(providerId)) {
                providerPortfolio.add(item);
            }
        }
        return providerPortfolio;
    }


    public static List<Review> getReviewsForProvider(String providerId) {

        return reviews;
    }
    public static List<Booking> getProviderBookings() {
        List<Booking> providerBookings = new ArrayList<>();

        // Filter bookings to show only those relevant to providers
        for (Booking booking : bookings) {
            // For demo, assume provider is involved in these bookings
            if (!booking.getStatus().equals(BookingStatus.PENDING)) {
                providerBookings.add(booking);
            }
        }

        return providerBookings;
    }
    
    public static List<JobRequest> getJobRequestsForProvider(String providerId) {
        List<JobRequest> providerJobs = new ArrayList<>();


        if (providerId.equals("provider_1")) {
            providerJobs.add(providerJobRequests.get(0));
            providerJobs.add(providerJobRequests.get(2));
        } else if (providerId.equals("provider_2")) {
            providerJobs.add(providerJobRequests.get(1));
            providerJobs.add(providerJobRequests.get(3));
        } else if (providerId.equals("provider_3")) {
            providerJobs.add(providerJobRequests.get(2));
        }

        return providerJobs;
    }
}