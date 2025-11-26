package com.skytexcoder.newyorkcityrecommendations.data

import com.skytexcoder.newyorkcityrecommendations.model.Category
import com.skytexcoder.newyorkcityrecommendations.model.Recommendation

object LocalRecommendationsDataProvider {
    val allRecommendations = listOf(
        // Coffee Shops
        Recommendation(
            1, Category.Coffee, "Devoción",
            "A farm-to-table coffee roaster sourcing beans directly from Colombia. Known for its skylit, plant-filled industrial space in Williamsburg.",
            "69 Grand St, Brooklyn, NY",
            "https://loremflickr.com/500/500/coffee,shop"
        ),
        Recommendation(
            2, Category.Coffee, "Sey Coffee",
            "A bright, airy Scandinavian-style coffee shop in Bushwick offering some of the best light roasts in the city.",
            "18 Grattan St, Brooklyn, NY",
            "https://loremflickr.com/500/500/latte,cafe"
        ),
        Recommendation(
            3, Category.Coffee, "Birch Coffee",
            "A beloved local chain known for its smooth cold brew and friendly, library-esque atmosphere.",
            "21 E 27th St, New York, NY",
            "https://loremflickr.com/500/500/espresso,bar"
        ),
        Recommendation(
            4, Category.Coffee, "Felix Roasting Co.",
            "An opulent, exquisitely designed cafe offering creative coffee cocktails and a stunning interior aesthetic.",
            "450 Park Ave S, New York, NY",
            "https://loremflickr.com/500/500/coffee,fancy"
        ),

        // Restaurants
        Recommendation(
            5, Category.Restaurants, "Katz's Delicatessen",
            "A legendary kosher-style deli serving massive pastrami sandwiches since 1888. Famous for the scene in 'When Harry Met Sally'.",
            "205 E Houston St, New York, NY",
            "https://loremflickr.com/500/500/pastrami,sandwich"
        ),
        Recommendation(
            6, Category.Restaurants, "Joe's Pizza",
            "The quintessential New York slice. No nonsense, just cheese, sauce, and a perfect crust in the West Village.",
            "7 Carmine St, New York, NY",
            "https://loremflickr.com/500/500/pizza,slice"
        ),
        Recommendation(
            7, Category.Restaurants, "Keens Steakhouse",
            "Historic steakhouse famous for its mutton chops and the thousands of clay pipes lining the ceiling.",
            "72 W 36th St, New York, NY",
            "https://loremflickr.com/500/500/steak,dinner"
        ),
        Recommendation(
            8, Category.Restaurants, "Balthazar",
            "A bustling, romantic French brasserie in SoHo that feels like it was transported straight from Paris.",
            "80 Spring St, New York, NY",
            "https://loremflickr.com/500/500/french,restaurant"
        ),

        // Parks
        Recommendation(
            9, Category.Parks, "Central Park",
            "The most famous urban park in the world. sprawling 843 acres of green meadows, sprawling waters, and gardens.",
            "Manhattan, NY",
            "https://loremflickr.com/500/500/central,park,nyc"
        ),
        Recommendation(
            10, Category.Parks, "The High Line",
            "A 1.45-mile-long elevated linear park, greenway and rail trail created on a former New York Central Railroad spur.",
            "New York, NY 10011",
            "https://loremflickr.com/500/500/highline,park"
        ),
        Recommendation(
            11, Category.Parks, "Bryant Park",
            "A beloved year-round destination. Known for its lush lawn, free activities, and the winter village ice rink.",
            "42nd St and 6th Ave, New York, NY",
            "https://loremflickr.com/500/500/park,picnic"
        ),
        Recommendation(
            12, Category.Parks, "Washington Square Park",
            "A marshalling ground for cultural advancement and a meeting place for students and locals, centered around the iconic arch.",
            "Greenwich Village, NY",
            "https://loremflickr.com/500/500/arch,park"
        ),

        // Shopping
        Recommendation(
            13, Category.Shopping, "Chelsea Market",
            "An enclosed urban food court, shopping mall, office building and television production facility.",
            "75 9th Ave, New York, NY",
            "https://loremflickr.com/500/500/market,shopping"
        ),
        Recommendation(
            14, Category.Shopping, "Brookfield Place",
            "A waterfront shopping and dining complex in the Financial District with luxury brands and great views.",
            "230 Vesey St, New York, NY",
            "https://loremflickr.com/500/500/mall,luxury"
        ),
        Recommendation(
            15, Category.Shopping, "Hudson Yards",
            "A massive new development featuring the 'Vessel' and a high-end seven-story shopping mall.",
            "20 Hudson Yards, New York, NY",
            "https://loremflickr.com/500/500/hudson,yards"
        ),

        // Kids
        Recommendation(
            16, Category.Kids, "Museum of Natural History",
            "One of the largest museums in the world, famous for its dinosaur skeletons and the giant blue whale model.",
            "200 Central Park West, New York, NY",
            "https://loremflickr.com/500/500/dinosaur,museum"
        ),
        Recommendation(
            17, Category.Kids, "Bronx Zoo",
            "The largest metropolitan zoo in the United States, offering diverse animal exhibits and kid-friendly attractions.",
            "2300 Southern Blvd, Bronx, NY",
            "https://loremflickr.com/500/500/zoo,animals"
        ),
        Recommendation(
            18, Category.Kids, "Jane's Carousel",
            "A restored 1922 carousel located in Brooklyn Bridge Park, housed in a beautiful glass pavilion.",
            "Old Dock St, Brooklyn, NY",
            "https://loremflickr.com/500/500/carousel,ride"
        )
    )
}