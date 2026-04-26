package com.geopulse.service;

import com.geopulse.entity.AnalysisResource;
import com.geopulse.entity.Country;
import com.geopulse.repository.AnalysisResourceRepository;
import com.geopulse.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import jakarta.annotation.PostConstruct;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AnalysisIngestionService {

    private final AnalysisResourceRepository analysisResourceRepository;
    private final CountryRepository countryRepository;

    private static final List<Map<String, Object>> SEED_RESOURCES = List.of(
            seedResource("pak-cfr-crisis-stability", "PAK", "Pakistan analysts assess crisis stability under regional pressure", "Pakistani strategic voices are increasingly focused on escalation control, fiscal fragility, and border signaling as simultaneous risk multipliers.", "ARTICLE", "ISSI Pakistan", "https://issi.org.pk/", "South Asia", "Pakistan,India,Escalation Control", "Pakistani Strategic Community", "Article", 1),
            seedResource("ind-orf-deterrence", "IND", "Indian analysts debate deterrence, coercion, and border signaling", "Indian commentary is centered on military posture, domestic political signaling, and how to manage two-front strategic pressure.", "ARTICLE", "Observer Research Foundation", "https://www.orfonline.org/", "South Asia", "India,China,Pakistan,Deterrence", "ORF", "Article", 2),
            seedResource("usa-csis-maritime", "USA", "US analysts map maritime chokepoints and escalation ladders", "American analysts are emphasizing supply chain risk, Gulf transit vulnerability, and the signaling value of naval deployments.", "ARTICLE", "CSIS", "https://www.csis.org/", "Global", "USA,Gulf,Shipping,Deterrence", "CSIS", "Article", 1),
            seedResource("chn-thinktank-strait", "CHN", "Chinese strategic commentary tracks Taiwan pressure and US posture", "Mainland analysis frames the issue around deterrence credibility, sovereignty narratives, and alliance encroachment.", "ARTICLE", "China Institute of International Studies", "https://www.ciis.org.cn/english/", "East Asia", "China,Taiwan,USA", "CIIS", "Article", 3),
            seedResource("sau-arabnews-regional", "SAU", "Saudi analysts focus on regional balancing and Red Sea exposure", "Saudi commentary highlights de-escalation priorities while keeping attention on maritime insecurity and energy corridor risk.", "ARTICLE", "Arab News", "https://www.arabnews.com/", "Middle East", "Saudi Arabia,Red Sea,Energy Security", "Arab News Analysis", "Article", 2),
            seedResource("irn-tehran-times-proxies", "IRN", "Iranian analysis stresses deterrence depth and proxy resilience", "Iran-linked commentary presents regional partner networks as strategic buffers against direct pressure from Washington and Israel.", "ARTICLE", "Tehran Times", "https://www.tehrantimes.com/", "Middle East", "Iran,Proxies,Israel,USA", "Tehran Times", "Article", 1),
            seedResource("gbr-rusi-europe-war", "GBR", "British analysts examine war sustainability in Europe", "UK analysis is centered on industrial capacity, escalation thresholds, and allied readiness over a long conflict cycle.", "ARTICLE", "RUSI", "https://www.rusi.org/", "Europe", "UK,Europe,Russia,Ukraine", "RUSI", "Article", 4),
            seedResource("fra-ifri-red-sea", "FRA", "French analysts weigh Red Sea risk against wider regional strategy", "French strategic writing links maritime pressure, force projection, and Europe’s dependence on stable sea lanes.", "ARTICLE", "IFRI", "https://www.ifri.org/en", "Europe / Middle East", "France,Red Sea,Maritime Security", "IFRI", "Article", 5),
            seedResource("deu-dgap-europe-security", "DEU", "German analysts debate security burdens and alliance adaptation", "German commentary focuses on strategic dependence, rearmament pacing, and the political costs of long-horizon deterrence.", "ARTICLE", "DGAP", "https://dgap.org/en", "Europe", "Germany,NATO,Deterrence", "DGAP", "Article", 6),
            seedResource("tur-anadolu-regional", "TUR", "Turkish analysts review regional mediation and hard-power leverage", "Analysis out of Turkey often blends mediation narratives with practical assessments of military geography and corridor control.", "ARTICLE", "Anadolu Agency", "https://www.aa.com.tr/en", "Middle East / Europe", "Turkey,Mediation,Regional Power", "Anadolu Analysis", "Article", 3),
            seedResource("isr-inss-northfront", "ISR", "Israeli analysts assess multi-front risk and deterrence fatigue", "Israeli strategic assessments remain focused on force readiness, northern front pressure, and long-duration mobilization costs.", "ARTICLE", "INSS", "https://www.inss.org.il/", "Middle East", "Israel,Lebanon,Iran,Deterrence", "INSS", "Article", 2),
            seedResource("egy-ahram-gaza", "EGY", "Egyptian analysis centers on Gaza spillover and border pressure", "Egyptian viewpoints emphasize humanitarian pressure, border management, and the regional consequences of prolonged instability.", "ARTICLE", "Ahram Online", "https://english.ahram.org.eg/", "Middle East / North Africa", "Egypt,Gaza,Border Security", "Ahram Online", "Article", 5),
            seedResource("rus-ria-ukraine-view", "RUS", "Russian commentary frames attrition and pressure politics as leverage", "Russian analysis tends to stress attritional advantage, Western fatigue, and coercive bargaining through sustained operational pressure.", "ARTICLE", "Russia in Global Affairs", "https://eng.globalaffairs.ru/", "Europe / Eurasia", "Russia,Ukraine,Attrition", "Russia in Global Affairs", "Article", 4),
            seedResource("ukr-kyivindependent-warview", "UKR", "Ukrainian analysts focus on defense sustainability and Western timing", "Ukrainian commentary emphasizes ammunition tempo, civilian resilience, and the strategic cost of delayed allied support.", "ARTICLE", "Kyiv Independent", "https://kyivindependent.com/", "Eastern Europe", "Ukraine,Defense,Western Aid", "Kyiv Independent", "Article", 1),
            seedResource("jpn-nikkei-strait", "JPN", "Japanese analysts watch Taiwan Strait risk through trade and alliance lenses", "Japanese analysis often links sea-lane exposure, alliance credibility, and industrial vulnerability in any East Asia crisis.", "ARTICLE", "Nikkei Asia", "https://asia.nikkei.com/", "East Asia", "Japan,Taiwan,Trade Security", "Nikkei Asia", "Article", 3),
            seedResource("kor-asan-deterrence", "KOR", "South Korean analysts connect peninsula readiness with wider regional tension", "Seoul-based assessments increasingly consider how North Korea risk and Taiwan contingencies interact with US force posture.", "ARTICLE", "The Asan Forum", "https://theasanforum.org/", "East Asia", "South Korea,North Korea,Taiwan,USA", "Asan Forum", "Article", 6)
    );

    @PostConstruct
    public void seedOnStartup() {
        refreshAnalysisResources();
    }

    @Scheduled(fixedRate = 3600000)
    @Transactional
    public void refreshAnalysisResources() {
        log.info("Refreshing country-based analysis resources...");
        LocalDateTime now = LocalDateTime.now();

        for (Map<String, Object> item : SEED_RESOURCES) {
            String iso = (String) item.get("iso");
            countryRepository.findByIsoCode(iso).ifPresent(country -> upsertResource(country, item, now));
        }
    }

    private static Map<String, Object> seedResource(String slug, String iso, String title, String summary, String type,
                                                     String source, String url, String region, String topics,
                                                     String analyst, String platform, int hoursAgo) {
        Map<String, Object> resource = new HashMap<>();
        resource.put("slug", slug);
        resource.put("iso", iso);
        resource.put("title", title);
        resource.put("summary", summary);
        resource.put("type", type);
        resource.put("source", source);
        resource.put("url", url);
        resource.put("region", region);
        resource.put("topics", topics);
        resource.put("analyst", analyst);
        resource.put("platform", platform);
        resource.put("hoursAgo", hoursAgo);
        return resource;
    }

    private void upsertResource(Country country, Map<String, Object> item, LocalDateTime now) {
        String slug = (String) item.get("slug");
        AnalysisResource resource = analysisResourceRepository.findBySlug(slug)
                .orElseGet(AnalysisResource::new);

        resource.setSlug(slug);
        resource.setTitle((String) item.get("title"));
        resource.setSummary((String) item.get("summary"));
        resource.setType((String) item.get("type"));
        resource.setSource((String) item.get("source"));
        resource.setResourceUrl((String) item.get("url"));
        resource.setSourceCountryIso(country.getIsoCode());
        resource.setSourceCountryName(country.getName());
        resource.setRegion((String) item.get("region"));
        resource.setTopicTags((String) item.get("topics"));
        resource.setAnalyst((String) item.get("analyst"));
        resource.setPlatform((String) item.get("platform"));
        resource.setPublishedAt(now.minusHours(((Number) item.get("hoursAgo")).longValue()));
        resource.setFetchedAt(now);
        resource.setCountry(country);

        analysisResourceRepository.save(resource);
    }
}
