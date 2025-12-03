-- AIRLINES
INSERT INTO
    Airline (Id, Name)
VALUES
    ('AB', 'Air Berlin');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('AJ', 'Air Japan');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('AM', 'Air Madagascar');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('AA', 'American Airlines');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('BA', 'British Airways');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('DL', 'Delta Airlines');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('JB', 'JetBlue Airways');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('LH', 'Lufthansa');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('SW', 'Southwest Airlines');

INSERT INTO
    Airline (Id, Name)
VALUES
    ('UA', 'United Airlines');

-- AIRPORTS
INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    ('TXL', 'Berlin Tegel', 'Berlin', 'Germany');

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'ORD',
        'Chicago O''Hare International',
        'Chicago',
        'Illinois'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'ATL',
        'Hartsfield-Jackson Atlanta Int',
        'Atlanta',
        'United States of America'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'TNR',
        'Ivato International',
        'Antananarivo',
        'Madagascar'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'JFK',
        'John F. Kennedy International',
        'New York',
        'United States of America'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'LGA',
        'LaGuardia',
        'New York',
        'United States of America'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'BOS',
        'Logan International',
        'Boston',
        'United States of America'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'LHR',
        'London Heathrow',
        'London',
        'United Kingdom'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'LAX',
        'Los Angeles International',
        'Los Angeles',
        'United States of America'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    (
        'SFO',
        'San Francisco International',
        'San Francisco',
        'United States of America'
    );

INSERT INTO
    Airport (Id, Name, City, Country)
VALUES
    ('HND', 'Tokyo International', 'Tokyo', 'Japan');

-- ADVANCE PURCHASE DISCOUNTS
-- Sample advance purchase discounts for airlines (not in demo data, but needed for schema)
INSERT INTO
    AdvPurchaseDiscount (AirlineID, Days, DiscountRate)
VALUES
    ('AA', 7, 5.00);

INSERT INTO
    AdvPurchaseDiscount (AirlineID, Days, DiscountRate)
VALUES
    ('AA', 14, 10.00);

INSERT INTO
    AdvPurchaseDiscount (AirlineID, Days, DiscountRate)
VALUES
    ('AA', 21, 15.00);

INSERT INTO
    AdvPurchaseDiscount (AirlineID, Days, DiscountRate)
VALUES
    ('JB', 7, 5.00);

INSERT INTO
    AdvPurchaseDiscount (AirlineID, Days, DiscountRate)
VALUES
    ('JB', 14, 12.00);

INSERT INTO
    AdvPurchaseDiscount (AirlineID, Days, DiscountRate)
VALUES
    ('AM', 7, 8.00);

-- FLIGHTS
INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('AA', 111, 100, '1010100', 0, 30);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('JB', 111, 150, '1111111', 0, 60);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('AM', 1337, 33, '0000001', 0, 90);

-- Mock data flights for delay testing
INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('AA', 100, 180, '1111111', 0, 30);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('AA', 101, 180, '1111111', 0, 30);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('DL', 200, 200, '1111111', 0, 45);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('DL', 201, 200, '1111111', 0, 45);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('UA', 150, 190, '1111111', 0, 60);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('UA', 151, 190, '1111111', 0, 60);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('BA', 250, 250, '1111111', 0, 90);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('BA', 251, 250, '1111111', 0, 90);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('LH', 300, 220, '1111111', 0, 60);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('JB', 400, 160, '1111111', 0, 45);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('SW', 500, 175, '1111111', 0, 30);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('AM', 600, 50, '1111111', 0, 90);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('AJ', 700, 200, '1111111', 0, 60);

INSERT INTO
    Flight (
        AirlineID,
        FlightNo,
        NoOfSeats,
        DaysOperating,
        MinLengthOfStay,
        MaxLengthOfStay
    )
VALUES
    ('AB', 800, 150, '1111111', 0, 45);

-- LEGS (Flight Segments with Stops)
INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'AA',
        111,
        1,
        'LGA',
        'LAX',
        '2011-01-05 11:00:00',
        '2011-01-05 17:00:00',
        '2011-01-05 11:05:00',
        '2011-01-05 17:08:00',
        'on-time'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'AA',
        111,
        2,
        'LAX',
        'HND',
        '2011-01-05 19:00:00',
        '2011-01-06 07:30:00',
        '2011-01-05 19:10:00',
        '2011-01-06 07:42:00',
        'on-time'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'JB',
        111,
        1,
        'SFO',
        'BOS',
        '2011-01-10 14:00:00',
        '2011-01-10 19:30:00',
        '2011-01-10 14:05:00',
        '2011-01-10 19:38:00',
        'on-time'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'JB',
        111,
        2,
        'BOS',
        'LHR',
        '2011-01-10 22:30:00',
        '2011-01-11 05:00:00',
        '2011-01-10 22:35:00',
        '2011-01-11 05:12:00',
        'on-time'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'AM',
        1337,
        1,
        'JFK',
        'TNR',
        '2011-01-13 07:00:00',
        '2011-01-14 03:00:00',
        '2011-01-13 07:00:00',
        '2011-01-14 02:55:00',
        'on-time'
    );

-- Mock delay data - Delayed flights
INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'AA',
        100,
        1,
        'JFK',
        'LAX',
        '2025-11-24 08:00:00',
        '2025-11-24 11:30:00',
        '2025-11-24 08:45:00',
        '2025-11-24 12:20:00',
        'delayed'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'DL',
        200,
        1,
        'ATL',
        'ORD',
        '2025-11-24 09:00:00',
        '2025-11-24 10:45:00',
        '2025-11-24 09:30:00',
        '2025-11-24 11:20:00',
        'delayed'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'UA',
        150,
        1,
        'SFO',
        'JFK',
        '2025-11-24 10:00:00',
        '2025-11-24 18:30:00',
        '2025-11-24 11:00:00',
        '2025-11-24 19:35:00',
        'delayed'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'BA',
        250,
        1,
        'LHR',
        'JFK',
        '2025-11-24 12:00:00',
        '2025-11-24 15:00:00',
        '2025-11-24 12:25:00',
        '2025-11-24 15:28:00',
        'delayed'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'LH',
        300,
        1,
        'TXL',
        'LHR',
        '2025-11-24 14:00:00',
        '2025-11-24 15:30:00',
        '2025-11-24 14:40:00',
        '2025-11-24 16:15:00',
        'delayed'
    );

-- Mock on-time flights
INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'JB',
        400,
        1,
        'BOS',
        'LAX',
        '2025-11-24 07:00:00',
        '2025-11-24 10:30:00',
        '2025-11-24 07:05:00',
        '2025-11-24 10:38:00',
        'on-time'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'SW',
        500,
        1,
        'ORD',
        'LAX',
        '2025-11-24 11:00:00',
        '2025-11-24 13:45:00',
        '2025-11-24 11:10:00',
        '2025-11-24 13:57:00',
        'on-time'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'AM',
        600,
        1,
        'TNR',
        'JFK',
        '2025-11-24 15:00:00',
        '2025-11-24 23:00:00',
        '2025-11-24 15:00:00',
        '2025-11-24 22:55:00',
        'on-time'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'AJ',
        700,
        1,
        'HND',
        'LAX',
        '2025-11-24 16:00:00',
        '2025-11-24 10:00:00',
        '2025-11-24 16:03:00',
        '2025-11-24 10:07:00',
        'on-time'
    );

-- Mock cancelled flight
INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'AB',
        800,
        1,
        'TXL',
        'LHR',
        '2025-11-24 18:00:00',
        '2025-11-24 19:30:00',
        NULL,
        NULL,
        'cancelled'
    );

-- Mock departed flights
INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'AA',
        101,
        1,
        'LGA',
        'ORD',
        '2025-11-24 19:00:00',
        '2025-11-24 21:00:00',
        '2025-11-24 19:05:00',
        NULL,
        'departed'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'DL',
        201,
        1,
        'ATL',
        'LAX',
        '2025-11-24 20:00:00',
        '2025-11-24 22:30:00',
        '2025-11-24 20:08:00',
        NULL,
        'departed'
    );

-- Mock arrived flights
INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'UA',
        151,
        1,
        'SFO',
        'BOS',
        '2025-11-24 06:00:00',
        '2025-11-24 14:30:00',
        '2025-11-24 06:05:00',
        '2025-11-24 14:40:00',
        'arrived'
    );

INSERT INTO
    Leg (
        AirlineID,
        FlightNo,
        LegNo,
        DepAirportID,
        ArrAirportID,
        DepTime,
        ArrTime,
        ActualDepTime,
        ActualArrTime,
        Status
    )
VALUES
    (
        'BA',
        251,
        1,
        'LHR',
        'BOS',
        '2025-11-24 08:00:00',
        '2025-11-24 11:00:00',
        '2025-11-24 08:00:00',
        '2025-11-24 11:00:00',
        'arrived'
    );

-- Note: The second stop is the final destination, deptTime seems incorrect in demo data
-- FARES
-- American Airlines Flight 111 Fares
INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('AA', 111, 'one-way', 'Economy', 600.00);

INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('AA', 111, 'one-way', 'First', 1500.00);

INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('AA', 111, 'roundtrip', 'Economy', 1000.00);

INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('AA', 111, 'hidden', 'Economy', 400.00);

-- JetBlue Airways Flight 111 Fares
INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('JB', 111, 'one-way', 'Economy', 300.00);

INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('JB', 111, 'one-way', 'First', 455.00);

INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('JB', 111, 'roundtrip', 'First', 800.00);

INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('JB', 111, 'hidden', 'First', 350.00);

-- Air Madagascar Flight 1337 Fares
INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('AM', 1337, 'one-way', 'First', 3030.00);

INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('AM', 1337, 'one-way', 'Economy', 1500.00);

INSERT INTO
    Fare (AirlineID, FlightNo, FareType, Class, Fare)
VALUES
    ('AM', 1337, 'hidden', 'First', 2500.00);

-- PERSONS
INSERT INTO
    Person (
        Id,
        FirstName,
        LastName,
        Address,
        City,
        State,
        ZipCode
    )
VALUES
    (
        1,
        'Jane',
        'Smith',
        '100 Nicolls Rd',
        'Stony Brook',
        'New York',
        11790
    );

INSERT INTO
    Person (
        Id,
        FirstName,
        LastName,
        Address,
        City,
        State,
        ZipCode
    )
VALUES
    (
        2,
        'John',
        'Doe',
        '123 N Fake Street',
        'New York',
        'New York',
        10001
    );

INSERT INTO
    Person (
        Id,
        FirstName,
        LastName,
        Address,
        City,
        State,
        ZipCode
    )
VALUES
    (
        3,
        'Rick',
        'Astley',
        '1337 Internet Lane',
        'Los Angeles',
        'California',
        90001
    );

-- CUSTOMERS
INSERT INTO
    Customer (
        Id,
        AccountNo,
        CreditCardNo,
        Email,
        CreationDate,
        Rating
    )
VALUES
    (
        1,
        1001,
        '1234567890123456',
        'awesomejane@ftw.com',
        '2010-01-01 00:00:00',
        8
    );

INSERT INTO
    Customer (
        Id,
        AccountNo,
        CreditCardNo,
        Email,
        CreationDate,
        Rating
    )
VALUES
    (
        2,
        1002,
        '2345678901234567',
        'jdoe@woot.com',
        '2010-06-15 00:00:00',
        7
    );

INSERT INTO
    Customer (
        Id,
        AccountNo,
        CreditCardNo,
        Email,
        CreationDate,
        Rating
    )
VALUES
    (
        3,
        1003,
        '3456789012345678',
        'rickroller@rolld.com',
        '2010-12-01 00:00:00',
        9
    );

INSERT INTO Person (
    Id, FirstName, LastName, Address, City, State, ZipCode
) VALUES (
    4,
    'Test',
    'Customer',
    '1 Test Street',
    'Stony Brook',
    'New York',
    11790
);

INSERT INTO Customer (
    Id, AccountNo, CreditCardNo, Email, CreationDate, Rating
) VALUES (
    4,
    1004,
    '9999888877776666',
    'customer@test.com',
    '2025-01-01 00:00:00',
    5
);

-- Manager person
INSERT INTO Person (Id, FirstName, LastName, Address, City, State, ZipCode)
VALUES (
    5,
    'Test',
    'Manager',
    '1 Manager Street',
    'Stony Brook',
    'New York',
    11790
);

-- Manager employee
INSERT INTO Employee (Id, SSN, Email, IsManager, StartDate, HourlyRate)
VALUES (
    5,
    111111111,
    'manager@test.com',
    TRUE,
    '2020-01-01',
    50.00
);

-- Rep person
INSERT INTO Person (Id, FirstName, LastName, Address, City, State, ZipCode)
VALUES (
    6,
    'Test',
    'Rep',
    '2 Rep Street',
    'Stony Brook',
    'New York',
    11790
);

-- Rep employee
INSERT INTO Employee (Id, SSN, Email, IsManager, StartDate, HourlyRate)
VALUES (
    6,
    222222222,
    'rep@test.com',
    FALSE,
    '2020-01-01',
    30.00
);

-- CUSTOMER PREFERENCES
INSERT INTO
    CustomerPreferences (AccountNo, Preference)
VALUES
    (1001, 'Window Seat');

INSERT INTO
    CustomerPreferences (AccountNo, Preference)
VALUES
    (1002, 'Aisle Seat');

INSERT INTO
    CustomerPreferences (AccountNo, Preference)
VALUES
    (1003, 'Extra Legroom');

-- PASSENGERS
INSERT INTO
    Passenger (Id, AccountNo)
VALUES
    (1, 1001);

INSERT INTO
    Passenger (Id, AccountNo)
VALUES
    (2, 1002);

INSERT INTO
    Passenger (Id, AccountNo)
VALUES
    (3, 1003);

--  RESERVATIONS
-- Reservation 111 - John Doe (2 legs on AA Flight 111)
-- TotalFare: $1200.00, BookingFee: $109.09 (approximately 10%)
INSERT INTO
    Reservation (
        ResrNo,
        ResrDate,
        BookingFee,
        TotalFare,
        RepSSN,
        AccountNo
    )
VALUES
    (
        111,
        '2011-01-01 10:00:00',
        109.09,
        1200.00,
        NULL,
        1002
    );

-- Reservation 222 - Jane Smith (1 leg on JB Flight 111)
-- TotalFare: $500.00, BookingFee: $45.45 (approximately 10%)
INSERT INTO
    Reservation (
        ResrNo,
        ResrDate,
        BookingFee,
        TotalFare,
        RepSSN,
        AccountNo
    )
VALUES
    (
        222,
        '2011-01-02 14:30:00',
        45.45,
        500.00,
        NULL,
        1001
    );

-- Reservation 333 - Rick Astley (1 leg on AM Flight 1337)
-- TotalFare: $3333.33, BookingFee: $303.03 (approximately 10%)
INSERT INTO
    Reservation (
        ResrNo,
        ResrDate,
        BookingFee,
        TotalFare,
        RepSSN,
        AccountNo
    )
VALUES
    (
        333,
        '2011-01-03 09:15:00',
        303.03,
        3333.33,
        NULL,
        1003
    );

-- INCLUDES (Reservation to Leg mapping)
-- John Doe's reservation includes legs 1 and 2 of AA Flight 111
INSERT INTO
    Includes (ResrNo, AirlineID, FlightNo, LegNo, Date)
VALUES
    (111, 'AA', 111, 1, '2011-01-05');

INSERT INTO
    Includes (ResrNo, AirlineID, FlightNo, LegNo, Date)
VALUES
    (111, 'AA', 111, 2, '2011-01-05');

-- Jane Smith's reservation includes leg 2 of JB Flight 111
-- deptDate from demo: 2011-01-14 22:30:00 (but this seems like time, date is 2011-01-10)
INSERT INTO
    Includes (ResrNo, AirlineID, FlightNo, LegNo, Date)
VALUES
    (222, 'JB', 111, 2, '2011-01-10');

-- Rick Astley's reservation includes leg 1 of AM Flight 1337
INSERT INTO
    Includes (ResrNo, AirlineID, FlightNo, LegNo, Date)
VALUES
    (333, 'AM', 1337, 1, '2011-01-13');

-- RESERVATION PASSENGERS (Seat assignments)
-- John Doe on Reservation 111
INSERT INTO
    ReservationPassenger (ResrNo, Id, AccountNo, SeatNo, Class, Meal)
VALUES
    (111, 2, 1002, '33F', 'Economy', 'Chips');

-- Jane Smith on Reservation 222
INSERT INTO
    ReservationPassenger (ResrNo, Id, AccountNo, SeatNo, Class, Meal)
VALUES
    (222, 1, 1001, '13A', 'First', 'Fish and Chips');

-- Rick Astley on Reservation 333
INSERT INTO
    ReservationPassenger (ResrNo, Id, AccountNo, SeatNo, Class, Meal)
VALUES
    (333, 3, 1003, '1A', 'First', 'Sushi');

-- AUCTIONS
-- Bid 1: John Doe's initial bid on AA 111 Economy (not accepted)
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1002,
        'AA',
        111,
        'Economy',
        '2011-01-05 00:00:00',
        400.00,
        FALSE
    );

-- Bid 2: John Doe's second bid on AA 111 Economy (higher bid, not accepted)
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1002,
        'AA',
        111,
        'Economy',
        '2011-01-05 10:30:00',
        450.00,
        FALSE
    );

-- Bid 3: John Doe's third bid on AA 111 Economy (accepted)
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1002,
        'AA',
        111,
        'Economy',
        '2011-01-05 14:00:00',
        500.00,
        TRUE
    );

-- Bid 4: Jane Smith bid on JB 111 Business class
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1001,
        'JB',
        111,
        'Business',
        '2011-01-08 09:00:00',
        800.00,
        FALSE
    );

-- Bid 5: Jane Smith higher bid on JB 111 Business class (accepted)
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1001,
        'JB',
        111,
        'Business',
        '2011-01-08 15:30:00',
        950.00,
        TRUE
    );

-- Bid 6: Rick Astley bid on AM 1337 First class
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1003,
        'AM',
        1337,
        'First',
        '2011-01-06 12:00:00',
        2500.00,
        FALSE
    );

-- Bid 7: Rick Astley higher bid on AM 1337 First class (accepted)
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1003,
        'AM',
        1337,
        'First',
        '2011-01-06 16:45:00',
        3000.00,
        TRUE
    );

-- Bid 8: Test customer bid on AA 100 Economy
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1004,
        'AA',
        100,
        'Economy',
        '2025-12-01 10:00:00',
        350.00,
        FALSE
    );

-- Bid 9: Test customer higher bid on AA 100 Economy
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1004,
        'AA',
        100,
        'Economy',
        '2025-12-01 14:30:00',
        425.00,
        FALSE
    );

-- Bid 10: Recent bid by Jane on DL 200 Business (for current testing)
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1001,
        'DL',
        200,
        'Business',
        '2025-12-02 11:15:00',
        750.00,
        FALSE
    );

-- Bid 11: Latest bid by Jane on DL 200 Business (accepted)
INSERT INTO
    Auctions (
        AccountNo,
        AirlineID,
        FlightNo,
        Class,
        Date,
        NYOP,
        Accepted
    )
VALUES
    (
        1001,
        'DL',
        200,
        'Business',
        '2025-12-02 16:45:00',
        850.00,
        TRUE
    );

-- LOGIN DATA
-- Employee logins
INSERT INTO
    Login (Username, Password, Role)
VALUES
    ('manager@test.com', '123', 'manager');

INSERT INTO
    Login (Username, Password, Role)
VALUES
    ('rep@test.com', '123', 'customerRepresentative');

-- Customer logins
INSERT INTO
    Login (Username, Password, Role)
VALUES
    ('awesomejane@ftw.com', '123', 'customer');

INSERT INTO
    Login (Username, Password, Role)
VALUES
    ('jdoe@woot.com', '123', 'customer');

INSERT INTO
    Login (Username, Password, Role)
VALUES
    ('rickroller@rolld.com', '123', 'customer');

INSERT INTO
    Login (Username, Password, Role)
VALUES
    ('customer@test.com', '123', 'customer');
