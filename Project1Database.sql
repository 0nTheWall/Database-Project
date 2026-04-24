-- Create database
CREATE DATABASE Project1Database;
USE Project1Database;

-- Table: WATER_SOURCE
CREATE TABLE WATER_SOURCE (
    source_id INT PRIMARY KEY,
    identification_number VARCHAR(50) UNIQUE NOT NULL,
    location VARCHAR(255) NOT NULL,
    quality_level INT CHECK (quality_level BETWEEN 1 AND 10),
    available_quantity DECIMAL(15, 2)
);

-- WATER_SOURCE INSERTS
INSERT INTO WATER_SOURCE VALUES
    (1, 'SRC-001', 'Cedar River', 8, 19000000000),
    (2, 'SRC-002', 'Tolt River', 7, 12000000000),
    (3, 'SRC-003', 'Kent Valley', 4, 40000000),
    (4, 'SRC-004', 'Green River', 5, 70000000),
    (5, 'SRC-005', 'Redmond Reservoir', 2, 6000000);


-- Table: WATER_TREATMENT_FACILITY
CREATE TABLE WATER_TREATMENT_FACILITY (
    facility_id INT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address VARCHAR(500),
    contact_name VARCHAR(255),
    contact_phone VARCHAR(20),
    monthly_water_quantity DECIMAL(15, 2),
    source_id INT NOT NULL,
    FOREIGN KEY (source_id) REFERENCES WATER_SOURCE(source_id)
);
-- WATER_TREATMENT_FACILITY INSERTS
INSERT INTO WATER_TREATMENT_FACILITY VALUES
    (1, 'Cedar Hills Water Treatment Plant', '16225 SE 192nd St, Renton, WA', 'John Miller', '425-555-0101', 45000000, 1),
    (2, 'Tolt Water Treatment Facility', '22620 NE Tolt Hill Rd, Carnation, WA', 'Sarah Chen', '425-555-0102', 38000000, 2),
    (3, 'South County Treatment Plant', '24600 132nd Ave SE, Kent, WA', 'Michael Torres', '253-555-0103', 15000000, 3),
    (4, 'Green River Filtration Plant', '28800 Green River Rd, Auburn, WA', 'Jennifer Davis', '253-555-0104', 25000000, 4),
    (5, 'Eastside Water Facility', '7805 159th Pl NE, Redmond, WA', 'Robert Kim', '425-555-0105', 8000000, 5);

-- Table: INVESTMENT
CREATE TABLE INVESTMENT (
    investment_id INT PRIMARY KEY,
    identification_number VARCHAR(50) UNIQUE NOT NULL,
    capital_cost DECIMAL(15, 2),
    operating_cost DECIMAL(15, 2),
    maintenance_cost DECIMAL(15, 2),
    quality_improvement_percent DECIMAL(5, 2),
    description TEXT
);

-- INVESTMENT
INSERT INTO INVESTMENT VALUES
    (1, 'INV-001', 5000000, 150000, 75000, 15.5, 'Advanced membrane filtration system upgrade'),
    (2, 'INV-002', 3500000, 100000, 50000, 12.0, 'Desalinization equipment installation'),
    (3, 'INV-003', 2000000, 80000, 40000, 8.5, 'Chlorination automation system'),
    (4, 'INV-004', 1500000, 60000, 30000, 6.0, 'Boiling sterilization units'),
    (5, 'INV-005', 4500000, 120000, 65000, 18.0, 'UV disinfection enhancement'),
    (6, 'INV-006', 2500000, 90000, 45000, 10.0, 'Multi-stage filtration system');


-- Table: TREATMENT
CREATE TABLE TREATMENT (
    treatment_id INT PRIMARY KEY,
    treatment_number VARCHAR(50) UNIQUE NOT NULL,
    treatment_name VARCHAR(255) NOT NULL,
    description TEXT
);

-- TREATMENT (as specified in project requirements)
INSERT INTO TREATMENT VALUES
    (1, 'TRT-001', 'Filtration', 'Physical separation process removing particles and sediments from water using filter media'),
    (2, 'TRT-002', 'Desalinization', 'Process of removing salt and minerals from saline water to produce fresh water'),
    (3, 'TRT-003', 'Chlorination', 'Chemical disinfection method using chlorine to kill bacteria and pathogens'),
    (4, 'TRT-004', 'Boiling', 'Thermal treatment method using high temperature to eliminate microorganisms'),
    (5, 'TRT-005', 'Disinfection', 'Process of destroying or inactivating pathogenic microorganisms in water');

-- Table: BUSINESS
CREATE TABLE BUSINESS (
    business_id INT PRIMARY KEY,
    identification_number VARCHAR(50) UNIQUE NOT NULL,
    business_name VARCHAR(255) NOT NULL,
    address VARCHAR(500),
    contact_name VARCHAR(255),
    start_date DATE,
    avg_water_consumption_monthly DECIMAL(15, 2),
    avg_waste_water_monthly DECIMAL(15, 2),
    business_type VARCHAR(20) NOT NULL
);

-- BUSINESS
INSERT INTO BUSINESS VALUES
    (1, 'BUS-001', 'Boeing Renton Factory', '800 Logan Ave N, Renton, WA', 'Steve Jobs', '2015-03-15', 850000, 720000, 'industrial'),
    (2, 'BUS-002', 'Microsoft Campus', '15010 NE 36th St, Redmond, WA', 'Aidan Ferriera', '2010-01-20', 1200000, 950000, 'industrial'),
    (3, 'BUS-003', 'Green Valley Farms', '18905 SE Green Valley Rd, Auburn, WA', 'DraymondBUSINESS Green', '2012-06-01', 450000, 180000, 'agricultural'),
    (4, 'BUS-004', 'Kent Industrial Park', '6800 S 228th St, Kent, WA', 'Stephen Curry', '2018-09-10', 620000, 530000, 'industrial'),
    (5, 'BUS-005', 'Carnation Dairy Co-op', '4106 Tolt Ave, Carnation, WA', 'LeBron James', '2008-04-25', 380000, 290000, 'agricultural'),
    (6, 'BUS-006', 'Amazon Fulfillment Center', '20529 59th Pl S, Kent, WA', 'Bill Gates', '2020-11-05', 750000, 600000, 'industrial');

-- Table: REGULATION
CREATE TABLE REGULATION (
    regulation_id INT PRIMARY KEY,
    identification_number VARCHAR(50) UNIQUE NOT NULL,
    regulation_name VARCHAR(255) NOT NULL,
    approval_date DATE,
    description TEXT
);

-- REGULATION
INSERT INTO REGULATION VALUES
    (1, 'REG-001', 'Washington Safe Drinking Water Act', '2020-01-15', 'State-level drinking water quality standards'),
    (2, 'REG-002', 'Clean Water Act Compliance', '2019-06-20', 'Federal wastewater discharge standards'),
    (3, 'REG-003', 'Industrial Effluent Standard', '2021-03-10', 'Maximum allowable pollutant levels for industrial discharge'),
    (4, 'REG-004', 'Agricultural Runoff Protection', '2022-08-01', 'Standards for agricultural water usage and runoff'),
    (5, 'REG-005', 'Emergency Water Quality Protocol', '2023-02-28', 'Emergency response standards for water contamination');

-- Junction Table: FACILITY_TREATMENT (facilities that CAN perform treatments)
CREATE TABLE FACILITY_TREATMENT (
    facility_id INT,
    treatment_id INT,
    PRIMARY KEY (facility_id, treatment_id),
    FOREIGN KEY (facility_id) REFERENCES WATER_TREATMENT_FACILITY(facility_id),
    FOREIGN KEY (treatment_id) REFERENCES TREATMENT(treatment_id)
);


-- FACILITY_TREATMENT (which treatments each facility CAN perform)
INSERT INTO FACILITY_TREATMENT VALUES
    (1, 1), (1, 2), (1, 3),
    (2, 1), (2, 3), (2, 5),
    (3, 1), (3, 2), (3, 3),
    (4, 1), (4, 3), (4, 4), (4, 5),
    (5, 1), (5, 3), (5, 5);

-- NEW: Table for recording individual treatment events (requirement a)
CREATE TABLE TREATMENT_EVENT (
    event_id INT PRIMARY KEY,
    facility_id INT NOT NULL,
    treatment_id INT NOT NULL,
    source_id INT NOT NULL,
    treatment_date DATE NOT NULL,
    water_quantity DECIMAL(15, 2),
    description TEXT,
    FOREIGN KEY (facility_id) REFERENCES WATER_TREATMENT_FACILITY(facility_id),
    FOREIGN KEY (treatment_id) REFERENCES TREATMENT(treatment_id),
    FOREIGN KEY (source_id) REFERENCES WATER_SOURCE(source_id)
);


-- TREATMENT_EVENT (actual treatment occurrences - requirement a)
INSERT INTO TREATMENT_EVENT VALUES
    (1, 1, 1, 1, '2024-11-01', 5000000, 'Routine filtration of Cedar River water'),
    (2, 1, 3, 1, '2024-11-01', 5000000, 'Chlorination following filtration'),
    (3, 2, 1, 2, '2024-11-02', 3800000, 'Pre-treatment filtration'),
    (4, 2, 5, 2, '2024-11-02', 3800000, 'Final disinfection stage'),
    (5, 3, 2, 3, '2024-11-03', 1200000, 'Desalinization of Kent Valley water'),
    (6, 4, 1, 4, '2024-11-05', 2500000, 'Multi-stage filtration process'),
    (7, 4, 4, 4, '2024-11-05', 2500000, 'Emergency boiling treatment'),
    (8, 5, 3, 5, '2024-11-08', 800000, 'Standard chlorination'),
    (9, 1, 1, 1, '2024-11-10', 4800000, 'Daily filtration cycle'),
    (10, 3, 3, 3, '2024-11-12', 1500000, 'Supplemental chlorination');

-- Junction Table: FACILITY_INVESTMENT
CREATE TABLE FACILITY_INVESTMENT (
    facility_id INT,
    investment_id INT,
    implementation_date DATE,
    status VARCHAR(50),
    PRIMARY KEY (facility_id, investment_id),
    FOREIGN KEY (facility_id) REFERENCES WATER_TREATMENT_FACILITY(facility_id),
    FOREIGN KEY (investment_id) REFERENCES INVESTMENT(investment_id)
);

-- FACILITY_INVESTMENT
INSERT INTO FACILITY_INVESTMENT VALUES
    (1, 1, '2024-01-15', 'Completed'),
    (1, 2, '2024-03-20', 'In Progress'),
    (2, 3, '2024-02-10', 'Planning'),
    (3, 4, '2024-04-05', 'Completed'),
    (3, 6, '2024-05-12', 'In Progress'),
    (4, 2, '2024-01-28', 'Completed'),
    (5, 1, '2024-06-15', 'Planning');

-- Junction Table: FACILITY_BUSINESS
CREATE TABLE FACILITY_BUSINESS (
    facility_id INT,
    business_id INT,
    service_start_date DATE,
    PRIMARY KEY (facility_id, business_id),
    FOREIGN KEY (facility_id) REFERENCES WATER_TREATMENT_FACILITY(facility_id),
    FOREIGN KEY (business_id) REFERENCES BUSINESS(business_id)
);

-- FACILITY_BUSINESS
INSERT INTO FACILITY_BUSINESS VALUES
    (1, 1, '2015-03-20'),
    (2, 2, '2010-02-01'),
    (2, 5, '2008-05-10'),
    (3, 4, '2018-10-01'),
    (3, 6, '2020-12-01'),
    (4, 3, '2012-07-15'),
    (5, 2, '2010-02-01');

-- Junction Table: REGULATION_TREATMENT (requirement b - regulations propose treatments)
CREATE TABLE REGULATION_TREATMENT (
    regulation_id INT,
    treatment_id INT,
    sequence_order INT,
    PRIMARY KEY (regulation_id, treatment_id),
    FOREIGN KEY (regulation_id) REFERENCES REGULATION(regulation_id),
    FOREIGN KEY (treatment_id) REFERENCES TREATMENT(treatment_id)
);

-- REGULATION_TREATMENT (which treatments each regulation proposes - requirement b)
INSERT INTO REGULATION_TREATMENT VALUES
    (1, 1, 1), (1, 3, 2), (1, 5, 3),
    (2, 1, 1), (2, 2, 2), (2, 3, 3),
    (3, 2, 1), (3, 3, 2), (3, 5, 3),
    (4, 1, 1), (4, 3, 2),
    (5, 3, 1), (5, 4, 2), (5, 5, 3);