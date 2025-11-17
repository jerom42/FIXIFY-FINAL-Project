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

        // add ng user if need pa ng marami sa provider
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
//------------------------------------ end of provider data --------------------------------------//
        // Job Requests
        providerJobRequests.add(new JobRequest(
                "1",
                "Fix Leaky Faucet",
                "Kitchen faucet is leaking badly, needs immediate repair",
                "Pending",
                "$75",
                "123 Main St, Manila",
                "1 hour ago"
        ));

        providerJobRequests.add(new JobRequest(
                "2",
                "Install Light Fixture",
                "Need new ceiling light installed in living room",
                "In Progress",
                "$120",
                "456 Oak Ave, Quezon City",
                "3 hours ago"
        ));

        providerJobRequests.add(new JobRequest(
                "3",
                "Aircon Cleaning",
                "Annual maintenance for 2 split-type aircons",
                "Accepted",
                "$150",
                "789 Elm St, Makati",
                "5 hours ago"
        ));

        jobRequests.addAll(providerJobRequests);
        jobRequests.add(new JobRequest(
                "4",
                "Paint Living Room",
                "Need walls painted in neutral color",
                "Completed",
                "$200",
                "321 Pine Rd, Pasig",
                "1 day ago"
        ));

        jobRequests.add(new JobRequest(
                "5",
                "Fix Door Lock",
                "Main door lock is broken and won't open properly",
                "Pending",
                "$80",
                "654 Maple Dr, Taguig",
                "2 days ago"
        ));
//---------------------------------- end of job req ----------------------------------------------//
        // BOOKINGS DATA - Example data ng bookings; add na lang if kulang pa hihi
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
        // CHAT MESSAGES DATA - Example conversations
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

        // Reviews
        reviews.add(new Review(
                "rev_1",
                "Franz Bin Laden",
                5.0f,
                "Excellent work! Very professional and finished on time.",
                "2025-10-28",
                "provider_1"
        ));

        reviews.add(new Review(
                "rev_2",
                "Carlo Stalin",
                4.5f,
                "Great service, but arrived 15 minutes late. Otherwise perfect!",
                "2025-10-27",
                "provider_2"
        ));

        reviews.add(new Review(
                "rev_3",
                "Robb Amin",
                5.0f,
                "Highly recommended! Very skilled and friendly.",
                "2025-10-26",
                "provider_3"
        ));

        reviews.add(new Review(
                "rev_4",
                "James Jung-il",
                4.0f,
                "Good work, reasonable price. Would hire again.",
                "2025-10-25",
                "provider_4"
        ));

        reviews.add(new Review(
                "rev_5",
                "David Heidler",
                3.5f,
                "Work was okay, but communication could be better.",
                "2025-10-24",
                "provider_5"
        ));

        reviews.add(new Review(
                "rev_6",
                "Jerome Akhundzada",
                5.0f,
                "Amazing service Hihi",
                "2025-10-29",
                "provider_6"
        ));
    }

    //-------------------------------------------end for reviews -------------------------------------//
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

    // Helper method to get portfolio items for a specific provider
    public static List<PortfolioItem> getPortfolioItemsForProvider(String providerId) {
        List<PortfolioItem> providerPortfolio = new ArrayList<>();
        for (PortfolioItem item : portfolioItems) {
            if (item.getProviderId().equals(providerId)) {
                providerPortfolio.add(item);
            }
        }
        return providerPortfolio;
    }
}