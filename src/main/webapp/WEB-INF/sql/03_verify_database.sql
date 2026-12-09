USE flower_species_db;

SELECT 'researchers' AS table_name, COUNT(*) AS records FROM researchers
UNION ALL SELECT 'flowers', COUNT(*) FROM flowers
UNION ALL SELECT 'flower_families', COUNT(*) FROM flower_families
UNION ALL SELECT 'habitats', COUNT(*) FROM habitats
UNION ALL SELECT 'countries', COUNT(*) FROM countries
UNION ALL SELECT 'seasons', COUNT(*) FROM seasons
UNION ALL SELECT 'colors', COUNT(*) FROM colors
UNION ALL SELECT 'tags', COUNT(*) FROM tags
UNION ALL SELECT 'flower_habitat', COUNT(*) FROM flower_habitat
UNION ALL SELECT 'flower_country', COUNT(*) FROM flower_country
UNION ALL SELECT 'flower_color', COUNT(*) FROM flower_color
UNION ALL SELECT 'flower_tag', COUNT(*) FROM flower_tag;

SELECT f.flower_id, f.common_name, f.scientific_name, ff.family_name, s.season_name
FROM flowers f
JOIN flower_families ff ON ff.family_id = f.family_id
JOIN seasons s ON s.season_id = f.season_id
ORDER BY f.common_name
LIMIT 10;

