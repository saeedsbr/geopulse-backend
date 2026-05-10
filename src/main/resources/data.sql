-- GeoPulse Seed Data

-- Countries
INSERT INTO countries (id, name, iso_code, region, flag_url) VALUES
(1, 'United States', 'USA', 'North America', '🇺🇸'),
(2, 'Russia', 'RUS', 'Europe/Asia', '🇷🇺'),
(3, 'China', 'CHN', 'East Asia', '🇨🇳'),
(4, 'Ukraine', 'UKR', 'Europe', '🇺🇦'),
(5, 'Israel', 'ISR', 'Middle East', '🇮🇱'),
(6, 'Palestine', 'PSE', 'Middle East', '🇵🇸'),
(7, 'Iran', 'IRN', 'Middle East', '🇮🇷'),
(8, 'Pakistan', 'PAK', 'South Asia', '🇵🇰'),
(9, 'India', 'IND', 'South Asia', '🇮🇳'),
(10, 'Turkey', 'TUR', 'Middle East/Europe', '🇹🇷'),
(11, 'Saudi Arabia', 'SAU', 'Middle East', '🇸🇦'),
(12, 'Syria', 'SYR', 'Middle East', '🇸🇾'),
(13, 'Yemen', 'YEM', 'Middle East', '🇾🇪'),
(14, 'Afghanistan', 'AFG', 'South Asia', '🇦🇫'),
(15, 'Iraq', 'IRQ', 'Middle East', '🇮🇶'),
(16, 'North Korea', 'PRK', 'East Asia', '🇰🇵'),
(17, 'South Korea', 'KOR', 'East Asia', '🇰🇷'),
(18, 'Taiwan', 'TWN', 'East Asia', '🇹🇼'),
(19, 'Myanmar', 'MMR', 'Southeast Asia', '🇲🇲'),
(20, 'Ethiopia', 'ETH', 'East Africa', '🇪🇹'),
(21, 'Sudan', 'SDN', 'North Africa', '🇸🇩'),
(22, 'Libya', 'LBY', 'North Africa', '🇱🇾'),
(23, 'Somalia', 'SOM', 'East Africa', '🇸🇴'),
(24, 'Lebanon', 'LBN', 'Middle East', '🇱🇧'),
(25, 'United Kingdom', 'GBR', 'Europe', '🇬🇧'),
(26, 'France', 'FRA', 'Europe', '🇫🇷'),
(27, 'Germany', 'DEU', 'Europe', '🇩🇪'),
(28, 'Egypt', 'EGY', 'North Africa', '🇪🇬'),
(29, 'Japan', 'JPN', 'East Asia', '🇯🇵'),
(30, 'Brazil', 'BRA', 'South America', '🇧🇷');

-- Conflicts
INSERT INTO conflicts (id, name, start_date, status, description, region, severity, created_at, updated_at) VALUES
(1, 'Russia-Ukraine War', '2022-02-24', 'ACTIVE', 'Full-scale Russian invasion of Ukraine, the largest conflict in Europe since World War II. Russia launched a multi-axis ground offensive alongside sustained missile and drone campaigns targeting Ukrainian infrastructure. (Source: ISW, Reuters, BBC)', 'Eastern Europe', 'CRITICAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'Israel-Palestine Conflict', '2023-10-07', 'ACTIVE', 'Escalation following Hamas attack on October 7, 2023 and subsequent Israeli military operations in Gaza, resulting in massive civilian displacement and infrastructure destruction. (Source: Al Jazeera, Reuters, UN OCHA)', 'Middle East', 'CRITICAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'Yemen Civil War', '2014-09-16', 'ACTIVE', 'Civil war between Houthi forces and the internationally recognized government, with Saudi-led coalition involvement. Over 150,000 killed and millions displaced. (Source: ACLED, Reuters, UNHCR)', 'Middle East', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'Syrian Civil War', '2011-03-15', 'FROZEN', 'Multi-sided civil war involving the Syrian government, opposition groups, ISIS, and Kurdish forces. Over 500,000 killed. (Source: SOHR, BBC, UNHCR)', 'Middle East', 'MEDIUM', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 'Myanmar Civil War', '2021-02-01', 'ACTIVE', 'Armed resistance against military junta following the 2021 coup. Widespread atrocities documented by UN fact-finding teams. (Source: UN Human Rights Council, AAPP, Reuters)', 'Southeast Asia', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 'Sudan Conflict', '2023-04-15', 'ACTIVE', 'Armed conflict between the Sudanese Armed Forces (SAF) and the Rapid Support Forces (RSF), with civilian massacres in Darfur. (Source: BBC, HRW, Reuters)', 'North Africa', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 'Ethiopia-Tigray Conflict', '2020-11-04', 'FROZEN', 'Conflict in northern Ethiopia involving federal government and Tigray forces. Pretoria ceasefire signed Nov 2022. (Source: International Crisis Group, AFP, Reuters)', 'East Africa', 'MEDIUM', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(8, 'Kashmir Conflict', '1947-10-22', 'FROZEN', 'Territorial dispute between India and Pakistan over the Kashmir region, with three wars fought and ongoing Line of Control tensions. (Source: CFR, BBC, IISS)', 'South Asia', 'MEDIUM', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(9, 'Taiwan Strait Tensions', '1949-01-01', 'FROZEN', 'Ongoing geopolitical tensions between China and Taiwan, with PLA military exercises and US arms sales raising regional risk. (Source: CSIS, Nikkei Asia, Reuters)', 'East Asia', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(10, 'Sahel Insurgency', '2012-01-01', 'ACTIVE', 'Jihadist insurgency across Mali, Burkina Faso, and Niger, linked to AQIM and ISGS. (Source: ACLED, ICG, France24)', 'West Africa', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(11, 'US-Iran Proxy War', '1979-11-04', 'ACTIVE', 'Decades-long strategic confrontation between the United States and Iran, fought primarily through proxy forces, sanctions, cyber operations, and maritime brinkmanship. Key theaters include Iraq, Syria, Yemen, Lebanon, and the Persian Gulf. Iran backs Hezbollah, Iraqi Shia militias, Houthis, and Hamas. The US maintains maximum pressure through sanctions, carrier deployments, and regional alliance management. (Source: Reuters, BBC, CFR, IISS)', 'Middle East / Global', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(12, 'Iran-Iraq War', '1980-09-22', 'RESOLVED', 'Eight-year war between Iran and Iraq (1980-1988) triggered by Iraqi invasion. One of the deadliest conflicts since WWII with an estimated 500,000-1,000,000 killed on both sides. Chemical weapons were used extensively by Iraq. The war ended in a UN-brokered ceasefire with no territorial changes. (Source: BBC, Britannica, IISS, UN Security Council Resolution 598)', 'Middle East', 'CRITICAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(13, 'India-Pakistan War of 1965', '1965-08-05', 'RESOLVED', 'Second war between India and Pakistan over Kashmir, involving large-scale tank battles and air engagements. The war ended with the Tashkent Declaration brokered by the Soviet Union with no significant territorial changes. (Source: BBC, Britannica, SIPRI)', 'South Asia', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(14, 'India-Pakistan War of 1971 (Bangladesh Liberation)', '1971-12-03', 'RESOLVED', 'War triggered by Pakistan''s military crackdown in East Pakistan. India intervened on the side of Bengali nationalists. Pakistan suffered a decisive defeat, losing East Pakistan which became Bangladesh. Over 90,000 Pakistani soldiers surrendered - the largest military surrender since WWII. (Source: BBC, CFR, Britannica, declassified US State Department cables)', 'South Asia', 'CRITICAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(15, 'Kargil War', '1999-05-03', 'RESOLVED', 'Limited war in the Kargil sector of Kashmir after Pakistani forces and militants infiltrated Indian-controlled territory. India launched a major military operation (Operation Vijay) to recapture the peaks. Internationally condemned as Pakistani aggression. Ended with Pakistani withdrawal under diplomatic pressure. (Source: BBC, IISS, Kargil Review Committee Report)', 'South Asia', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Conflict participants
INSERT INTO conflict_participants (conflict_id, country_id, role) VALUES
-- Russia-Ukraine War
(1, 2, 'AGGRESSOR'), (1, 4, 'DEFENDER'), (1, 1, 'ALLY'), (1, 25, 'ALLY'), (1, 26, 'ALLY'), (1, 27, 'ALLY'),
-- Israel-Palestine
(2, 5, 'AGGRESSOR'), (2, 6, 'DEFENDER'), (2, 7, 'ALLY'), (2, 1, 'ALLY'),
-- Yemen Civil War
(3, 13, 'AGGRESSOR'), (3, 11, 'ALLY'),
-- Syrian Civil War
(4, 12, 'AGGRESSOR'), (4, 24, 'ALLY'),
-- Myanmar
(5, 19, 'AGGRESSOR'),
-- Sudan
(6, 21, 'AGGRESSOR'),
-- Kashmir
(8, 8, 'DEFENDER'), (8, 9, 'AGGRESSOR'),
-- Taiwan Strait
(9, 3, 'AGGRESSOR'), (9, 18, 'DEFENDER'), (9, 1, 'ALLY'),
-- US-Iran Proxy War: US is aggressor (sanctions/pressure), Iran is defender (resistance posture), with allies on each side
(11, 1, 'AGGRESSOR'), (11, 7, 'DEFENDER'), (11, 5, 'ALLY'), (11, 11, 'ALLY'),
-- Iran-Iraq War
(12, 15, 'AGGRESSOR'), (12, 7, 'DEFENDER'),
-- India-Pakistan 1965
(13, 9, 'DEFENDER'), (13, 8, 'AGGRESSOR'),
-- India-Pakistan 1971
(14, 9, 'AGGRESSOR'), (14, 8, 'DEFENDER'),
-- Kargil War
(15, 8, 'AGGRESSOR'), (15, 9, 'DEFENDER');

-- Country Profiles
INSERT INTO country_profiles (id, country_id, political_system, current_leadership, summary, war_history, conflict_record, strategic_programs, intelligence_assessment, population, gdp_usd, military_strength, last_updated) VALUES
(1, 1, 'Federal Presidential Republic', 'President Joe Biden', 'The United States is the world''s largest economy and most powerful military force, playing a central role in global geopolitics through NATO and bilateral alliances.', 'The United States emerged from the world wars as a global expeditionary power, later shaping the Cold War order through Korea, Vietnam, the Gulf War, Afghanistan, and Iraq.', 'Recent conflict exposure is concentrated in indirect support, deterrence deployments, maritime security, and escalation management rather than territorial war on home soil.', 'Maintains the world''s largest nuclear triad, long-range precision strike systems, carrier strike groups, and global ISR architecture.', 'Washington remains the principal external balancer in multiple theaters, but force dispersion and political fatigue constrain sustained crisis response.', 331000000, 25460000000000, 'Ranked #1 globally', CURRENT_TIMESTAMP),
(2, 2, 'Federal Semi-Presidential Republic', 'President Vladimir Putin', 'Russia is a major nuclear power and energy exporter, currently engaged in the largest European conflict since WWII.', 'Russia''s military history spans imperial expansion, the Soviet role in World War II, Afghanistan, Chechnya, Georgia, Syria, and the ongoing Ukraine war.', 'Moscow has absorbed major casualties and sanctions pressure in Ukraine while preserving strategic depth through mobilization and energy leverage.', 'Possesses one of the world''s two largest nuclear arsenals, advanced missile forces, air defense layers, and heavy artillery mass.', 'Russia remains dangerous because it can trade time, attrition, and coercive signaling even when conventional performance is uneven.', 144000000, 1780000000000, 'Ranked #2 globally', CURRENT_TIMESTAMP),
(3, 3, 'Single-Party Socialist Republic', 'President Xi Jinping', 'China is the world''s second-largest economy with rapidly modernizing military capabilities and growing global influence.', 'Modern Chinese military history includes the civil war conclusion, Korea, the Sino-Indian War, the Sino-Vietnamese War, and sustained gray-zone coercion near Taiwan and the South China Sea.', 'Beijing avoids major direct war but uses prolonged pressure, military modernization, and maritime assertions to shape regional outcomes.', 'Expanding nuclear arsenal, anti-access missile systems, naval shipbuilding surge, and dual-use industrial capacity.', 'China is best understood as a pacing challenge whose main leverage comes from scale, patience, and industrial depth rather than immediate invasion timelines everywhere.', 1400000000, 17960000000000, 'Ranked #3 globally', CURRENT_TIMESTAMP),
(4, 7, 'Islamic Republic', 'Supreme Leader Ali Khamenei', 'Iran is a major regional power in the Middle East with significant influence through proxy groups across the region.', 'Iran''s modern war memory is anchored by the Iran-Iraq War, tanker war episodes, sanctions-era brinkmanship, covert confrontation with Israel, and episodic clashes through partner militias.', 'Tehran mixes direct missile signaling with proxy pressure in Iraq, Syria, Lebanon, Yemen, and the Gulf, accepting economic pain in exchange for strategic depth.', 'Nuclear enrichment, ballistic missile programs, drone production, and proxy network development form the core of Iran''s strategic posture.', 'Iran is strongest when it can raise regional costs without crossing the threshold into full conventional war with the United States or Israel.', 88000000, 388000000000, 'Ranked #14 globally', CURRENT_TIMESTAMP),
(5, 8, 'Federal Parliamentary Republic', 'Prime Minister Shehbaz Sharif', 'Pakistan is a nuclear-armed state with significant strategic importance in South Asia and the Muslim world.', 'Pakistan''s war history centers on the 1947-48, 1965, and 1971 wars with India, the Kargil conflict, frontier militancy, and decades of security competition in Afghanistan.', 'Islamabad carries a mixed record: territorial loss in 1971 leading to Bangladesh''s independence, deterrence stability through nuclearization, and persistent low-intensity confrontation in Kashmir.', 'Strategic capabilities include a fast-growing nuclear deterrent, ballistic and cruise missile programs, and deep security cooperation with China.', 'Pakistan''s strategic logic is shaped by India parity concerns, domestic economic fragility, and the constant need to balance deterrence with escalation control.', 230000000, 376000000000, 'Ranked #9 globally', CURRENT_TIMESTAMP),
(6, 9, 'Federal Parliamentary Republic', 'Prime Minister Narendra Modi', 'India is the world''s most populous country and a rising economic power with the fourth-largest military.', 'India''s war record includes the 1947-48, 1965, and 1971 wars with Pakistan, the 1962 war with China, Kargil in 1999, and recurring border crises.', 'New Delhi frames itself as a status-quo power, but remains engaged in live border competition with both Pakistan and China.', 'India maintains a nuclear deterrent, blue-water naval ambitions, indigenous missile programs, and growing Western defense integration.', 'India''s advantage is long-run scale and economic trajectory, but it still faces simultaneous continental and maritime security demands.', 1420000000, 3730000000000, 'Ranked #4 globally', CURRENT_TIMESTAMP),
(7, 5, 'Parliamentary Democracy', 'Prime Minister Benjamin Netanyahu', 'Israel remains central to the regional security environment, balancing direct threats and proxy confrontation.', 'Israel''s conflict history includes the 1948 war, 1967, 1973, Lebanon campaigns, repeated Gaza wars, covert competition with Iran, and persistent regional deterrence operations.', 'The state has preserved military superiority but at the cost of recurring mobilization, asymmetric warfare, and political strain from unresolved regional questions.', 'Strategic depth comes from presumed nuclear deterrence, advanced missile defense, cyber capability, and airpower integration with Western systems.', 'Israel remains tactically dominant but strategically exposed to long-duration multi-front pressure from state and non-state actors.', 9800000, 525000000000, 'Advanced regional military power', CURRENT_TIMESTAMP),
(8, 11, 'Absolute monarchy', 'Crown Prince Mohammed bin Salman (MBS) as de facto ruler', 'Saudi Arabia is the world''s largest oil exporter, pursuing Vision 2030 diversification while navigating Iran rivalry, Yemen aftermath, and evolving US relations.', 'Saudi military engagement includes the 1991 Gulf War coalition, the Yemen intervention since 2015, and confrontation with Iran-backed Houthi attacks.', 'Saudi Arabia has relied primarily on coalition warfare and Western military partnerships rather than independent large-scale operations.', 'Massive defense procurement, ballistic missile acquisition from China, nuclear energy ambitions, and NEOM megaproject investments.', 'The Kingdom is pivoting from oil dependence while maintaining regional influence through economic leverage and diplomatic normalization efforts.', 36000000, 1069000000000, 'Well-equipped force with advanced Western and Chinese weapons systems', CURRENT_TIMESTAMP);

-- Country Relations
INSERT INTO country_relations (id, country_id, related_country_id, relation_type, description, strength) VALUES
(1, 1, 2, 'RIVAL', 'Strategic rivalry spanning nuclear deterrence, proxy conflicts, and geopolitical competition.', 9),
(2, 1, 3, 'RIVAL', 'Economic competition and strategic rivalry, particularly over Taiwan and trade.', 8),
(3, 1, 4, 'ALLY', 'Strong alliance with significant military and economic aid since 2022.', 9),
(4, 1, 5, 'ALLY', 'Long-standing strategic alliance with substantial military aid.', 10),
(5, 2, 4, 'RIVAL', 'Active military conflict since February 2022.', 10),
(6, 2, 3, 'ALLY', 'Strategic partnership deepened since 2022, including energy and military cooperation.', 8),
(7, 2, 7, 'ALLY', 'Growing military cooperation and economic ties.', 7),
(8, 7, 5, 'RIVAL', 'Proxy warfare and ideological opposition across the Middle East.', 10),
(9, 7, 11, 'RIVAL', 'Regional rivalry for influence in the Middle East.', 8),
(10, 8, 9, 'RIVAL', 'Historical rivalry over Kashmir with nuclear dimensions.', 9),
(11, 8, 3, 'ALLY', 'All-weather strategic partnership with economic corridor projects.', 9),
(12, 9, 1, 'ALLY', 'Growing strategic partnership and defense cooperation.', 7),
(13, 3, 18, 'RIVAL', 'Beijing claims sovereignty over Taiwan, a major flashpoint in East Asia.', 10),
(14, 1, 18, 'ALLY', 'Strategic support and arms sales under Taiwan Relations Act.', 8);

-- Conflict events
INSERT INTO conflict_events (id, conflict_id, event_type, title, description, latitude, longitude, event_date, source, confidence_level) VALUES
(1, 1, 'Frontline', 'Drone and artillery exchanges intensify near contested sector', 'Cross-source reporting indicates sustained pressure on supply routes and local energy infrastructure.', 48.3794, 31.1656, DATEADD('HOUR', -6, CURRENT_TIMESTAMP), 'ISW + Reuters', 'VERIFIED'),
(2, 2, 'Airstrike', 'New strikes reported near densely populated urban zone', 'Local reporting and follow-on satellite checks suggest significant infrastructure damage.', 31.5017, 34.4668, DATEADD('HOUR', -10, CURRENT_TIMESTAMP), 'Al Jazeera + Reuters', 'VERIFIED'),
(3, 9, 'Naval Activity', 'Carrier transit and PLA air sorties raise deterrence signaling', 'Exercises remain below immediate crisis threshold but sustain elevated regional alertness.', 23.6978, 120.9605, DATEADD('HOUR', -20, CURRENT_TIMESTAMP), 'Defense ministry releases', 'MEDIUM');

-- Conflict stats
INSERT INTO conflict_stats (id, conflict_id, country_id, casualties, territory_change_sq_km, economic_loss_usd, confidence_level, recorded_at) VALUES
(1, 1, 4, 162000, -12850, 286000000000, 'HIGH', DATEADD('DAY', -1, CURRENT_TIMESTAMP)),
(2, 1, 2, 123000, 12850, 200000000000, 'MEDIUM', DATEADD('DAY', -1, CURRENT_TIMESTAMP)),
(3, 2, 5, 42000, 0, 18000000000, 'MEDIUM', DATEADD('DAY', -1, CURRENT_TIMESTAMP)),
(4, 2, 6, 56000, 0, 12000000000, 'MEDIUM', DATEADD('DAY', -1, CURRENT_TIMESTAMP)),
(5, 9, 18, 12, 0, 900000000, 'LOW', DATEADD('DAY', -2, CURRENT_TIMESTAMP)),
(6, 8, 8, 8400, 0, 4000000000, 'MEDIUM', DATEADD('DAY', -3, CURRENT_TIMESTAMP));

-- News articles
INSERT INTO news_articles (id, title, content, source, source_url, image_url, published_at, fetched_at, confidence_level, category, conflict_id) VALUES
(1, 'Washington and Tehran trade warnings after Gulf security incident', 'Officials on both sides used calibrated rhetoric, but shipping insurers lifted risk premiums for several corridors.', 'Reuters', 'https://example.com/news/us-iran-gulf', NULL, DATEADD('HOUR', -4, CURRENT_TIMESTAMP), DATEADD('HOUR', -4, CURRENT_TIMESTAMP), 'VERIFIED', 'Conflict', 2),
(2, 'Aid pipeline and energy resilience dominate Kyiv support talks', 'European partners focused on air defense replenishment, fiscal support, and grid hardening ahead of summer demand.', 'Financial Times', 'https://example.com/news/ukraine-aid', NULL, DATEADD('HOUR', -7, CURRENT_TIMESTAMP), DATEADD('HOUR', -7, CURRENT_TIMESTAMP), 'VERIFIED', 'Diplomacy', 1),
(3, 'Regional militaries monitor elevated activity around Taiwan Strait', 'Open-source tracking and official releases suggest heightened signaling rather than immediate pre-invasion preparation.', 'Nikkei Asia', 'https://example.com/news/taiwan-strait', NULL, DATEADD('HOUR', -12, CURRENT_TIMESTAMP), DATEADD('HOUR', -12, CURRENT_TIMESTAMP), 'DISPUTED', 'Military', 9),
(4, 'Pakistan balances Gulf ties, border security, and inflation pressure', 'Islamabad faces overlapping domestic and regional constraints while trying to preserve external financing options.', 'Dawn', 'https://example.com/news/pakistan-balance', NULL, DATEADD('HOUR', -16, CURRENT_TIMESTAMP), DATEADD('HOUR', -16, CURRENT_TIMESTAMP), 'VERIFIED', 'Country Intelligence', 8),
(5, 'US and Iran exchange new warnings after proxy strike fears rise', 'Reuters and regional coverage indicate heightened alertness around proxy retaliation scenarios, maritime chokepoints, and force protection.', 'Reuters', 'https://example.com/news/us-iran-proxy-warning', NULL, DATEADD('HOUR', -2, CURRENT_TIMESTAMP), DATEADD('HOUR', -2, CURRENT_TIMESTAMP), 'VERIFIED', 'Conflict', 2),
(6, 'Al Jazeera review tracks pressure on Iran network after Gulf disruption concern', 'Regional reporting highlights how shipping risk, militia signaling, and nuclear diplomacy remain intertwined in the current US-Iran picture.', 'Al Jazeera', 'https://example.com/news/aljazeera-iran-gulf-pressure', NULL, DATEADD('HOUR', -5, CURRENT_TIMESTAMP), DATEADD('HOUR', -5, CURRENT_TIMESTAMP), 'VERIFIED', 'Analysis', 2);

INSERT INTO news_article_countries (news_article_id, country_id) VALUES
(1, 1), (1, 7), (1, 5),
(2, 4), (2, 1), (2, 2),
(3, 3), (3, 18), (3, 1),
(4, 8), (4, 7), (4, 1),
(5, 1), (5, 7), (5, 5),
(6, 7), (6, 1), (6, 11);

-- Analysis videos
INSERT INTO analysis_videos (id, title, description, youtube_video_id, channel_name, thumbnail_url, published_at, duration, conflict_id) VALUES
(1, 'Why the Gulf deterrence cycle keeps repeating', 'Breakdown of naval chokepoints, sanctions leverage, and proxy signaling around Iran and the Gulf.', 'abc123xyz01', 'CaspianReport', NULL, DATEADD('DAY', -3, CURRENT_TIMESTAMP), '14:22', 2),
(2, 'Ukraine attrition, aid, and escalation ladders', 'A strategic overview of battlefield tempo, industrial support, and deterrence framing.', 'def456uvw02', 'Zeihan on Geopolitics', NULL, DATEADD('DAY', -5, CURRENT_TIMESTAMP), '18:05', 1);

INSERT INTO video_countries (video_id, country_id) VALUES
(1, 1), (1, 7), (1, 5),
(2, 4), (2, 2), (2, 1);

-- Alerts
INSERT INTO alerts (id, title, message, alert_type, severity, conflict_id, country_id, created_at, is_read) VALUES
(1, 'Critical maritime risk update', 'Escort posture changed in the Gulf after renewed disruption warnings.', 'BREAKING', 'CRITICAL', 2, 7, DATEADD('HOUR', -3, CURRENT_TIMESTAMP), FALSE),
(2, 'New sanctions package published', 'Analysts reviewing procurement network exposure and likely retaliation paths.', 'UPDATE', 'HIGH', NULL, 7, DATEADD('HOUR', -8, CURRENT_TIMESTAMP), FALSE),
(3, 'Air defense aid tranche coordinated', 'Partners aligned on sequencing for additional defensive support.', 'UPDATE', 'MEDIUM', 1, 4, DATEADD('HOUR', -14, CURRENT_TIMESTAMP), FALSE);

-- Users
INSERT INTO users (id, username, email, password, role, enabled, created_at, updated_at) VALUES
(1, 'demo', 'demo@geopulse.local', '$2a$10$DowJonesMockHashForDemoOnly123456789012345678901234', 'USER', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
 
-- Restart sequences to prevent ID conflicts with auto-ingestion
ALTER TABLE news_articles ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM news_articles);
ALTER TABLE conflict_events ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM conflict_events);
ALTER TABLE conflict_stats ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM conflict_stats);
ALTER TABLE alerts ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM alerts);
ALTER TABLE analysis_videos ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM analysis_videos);
ALTER TABLE analysis_resources ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM analysis_resources);
ALTER TABLE countries ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM countries);
ALTER TABLE country_profiles ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM country_profiles);
ALTER TABLE country_relations ALTER COLUMN id RESTART WITH (SELECT MAX(id) + 1 FROM country_relations);
