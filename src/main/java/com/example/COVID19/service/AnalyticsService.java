package com.example.COVID19.service;

import com.example.COVID19.repository.*;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AnalyticsService {

    private final CovidDeathRepository deathRepository;
    private final CountryWiseLatestRepository countryLatestRepository;
    private final DayWiseDataRepository dayWiseRepository;
    private final WorldometerDataRepository worldometerRepository;
    private final UsCountyCovidDataRepository usCountyRepository;
    private final Covid19CleanCompleteRepository covid19CleanRepository;

    public AnalyticsService(CovidDeathRepository deathRepository,
                            CountryWiseLatestRepository countryLatestRepository,
                            DayWiseDataRepository dayWiseRepository,
                            WorldometerDataRepository worldometerRepository,
                            UsCountyCovidDataRepository usCountyRepository,
                            Covid19CleanCompleteRepository covid19CleanRepository) {
        this.deathRepository = deathRepository;
        this.countryLatestRepository = countryLatestRepository;
        this.dayWiseRepository = dayWiseRepository;
        this.worldometerRepository = worldometerRepository;
        this.usCountyRepository = usCountyRepository;
        this.covid19CleanRepository = covid19CleanRepository;
    }

    public Map<String, Object> getCombinedAnalytics() {
        Map<String, Object> analytics = new HashMap<>();
        analytics.put("totalDeathRecords", deathRepository.count());
        analytics.put("totalCountries", countryLatestRepository.count());
        analytics.put("totalDayWiseRecords", dayWiseRepository.count());
        analytics.put("totalWorldometerRecords", worldometerRepository.count());
        analytics.put("totalUsCountyRecords", usCountyRepository.count());
        analytics.put("totalCountryDailyRecords", covid19CleanRepository.count());
        return analytics;
    }
}
