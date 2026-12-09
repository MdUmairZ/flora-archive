# Flower Image Names

Place downloaded images in:

`src/main/webapp/images/flowers/`

Use either the `.jpg` or `.webp` filename. The application now accepts only `.jpg` and `.webp` uploads.

If you choose `.webp` for all seed images, run this SQL after loading seed data:

```sql
UPDATE flowers
SET image_path = REPLACE(image_path, '.jpg', '.webp');
```

| Flower name | JPG filename | WEBP filename |
|---|---|---|
| Rose | rose.jpg | rose.webp |
| Lotus | lotus.jpg | lotus.webp |
| Sunflower | sunflower.jpg | sunflower.webp |
| Tulip | tulip.jpg | tulip.webp |
| Orchid | orchid.jpg | orchid.webp |
| Marigold | marigold.jpg | marigold.webp |
| Jasmine | jasmine.jpg | jasmine.webp |
| Hibiscus | hibiscus.jpg | hibiscus.webp |
| Lavender | lavender.jpg | lavender.webp |
| Daisy | daisy.jpg | daisy.webp |
| Daffodil | daffodil.jpg | daffodil.webp |
| Peony | peony.jpg | peony.webp |
| Chrysanthemum | chrysanthemum.jpg | chrysanthemum.webp |
| Carnation | carnation.jpg | carnation.webp |
| Gardenia | gardenia.jpg | gardenia.webp |
| Magnolia | magnolia.jpg | magnolia.webp |
| Water Lily | water_lily.jpg | water_lily.webp |
| Iris | iris.jpg | iris.webp |
| Poppy | poppy.jpg | poppy.webp |
| Geranium | geranium.jpg | geranium.webp |
| Bougainvillea | bougainvillea.jpg | bougainvillea.webp |
| Frangipani | frangipani.jpg | frangipani.webp |
| Anthurium | anthurium.jpg | anthurium.webp |
| Bird of Paradise | bird_of_paradise.jpg | bird_of_paradise.webp |
| Bluebell | bluebell.jpg | bluebell.webp |
| Foxglove | foxglove.jpg | foxglove.webp |
| Forget-me-not | forget_me_not.jpg | forget_me_not.webp |
| Snapdragon | snapdragon.jpg | snapdragon.webp |
| Morning Glory | morning_glory.jpg | morning_glory.webp |
| Primrose | primrose.jpg | primrose.webp |
| Azalea | azalea.jpg | azalea.webp |
| Camellia | camellia.jpg | camellia.webp |
| Dahlia | dahlia.jpg | dahlia.webp |
| Zinnia | zinnia.jpg | zinnia.webp |
| Cosmos | cosmos.jpg | cosmos.webp |
| Petunia | petunia.jpg | petunia.webp |
| Pansy | pansy.jpg | pansy.webp |
| Violet | violet.jpg | violet.webp |
| Crocus | crocus.jpg | crocus.webp |
| Saffron Crocus | saffron_crocus.jpg | saffron_crocus.webp |
| Hyacinth | hyacinth.jpg | hyacinth.webp |
| Lily | lily.jpg | lily.webp |
| Calla Lily | calla_lily.jpg | calla_lily.webp |
| Gladiolus | gladiolus.jpg | gladiolus.webp |
| Freesia | freesia.jpg | freesia.webp |
| Sweet Pea | sweet_pea.jpg | sweet_pea.webp |
| Bleeding Heart | bleeding_heart.jpg | bleeding_heart.webp |
| Aster | aster.jpg | aster.webp |
| Coneflower | coneflower.jpg | coneflower.webp |
| Black-eyed Susan | black_eyed_susan.jpg | black_eyed_susan.webp |
| Calendula | calendula.jpg | calendula.webp |
| Chamomile | chamomile.jpg | chamomile.webp |
| Yarrow | yarrow.jpg | yarrow.webp |
| Edelweiss | edelweiss.jpg | edelweiss.webp |
| Protea | protea.jpg | protea.webp |
| Banksia | banksia.jpg | banksia.webp |
| Waratah | waratah.jpg | waratah.webp |
| Kangaroo Paw | kangaroo_paw.jpg | kangaroo_paw.webp |
| Bottlebrush | bottlebrush.jpg | bottlebrush.webp |
| Passion Flower | passion_flower.jpg | passion_flower.webp |
| Heliconia | heliconia.jpg | heliconia.webp |
| Ginger Lily | ginger_lily.jpg | ginger_lily.webp |
| Canna Lily | canna_lily.jpg | canna_lily.webp |
| Tuberose | tuberose.jpg | tuberose.webp |
| Night-blooming Jasmine | night_blooming_jasmine.jpg | night_blooming_jasmine.webp |
| Queen of the Night | queen_of_the_night.jpg | queen_of_the_night.webp |
| Desert Rose | desert_rose.jpg | desert_rose.webp |
| Prickly Pear Flower | prickly_pear.jpg | prickly_pear.webp |
| Aloe Vera Flower | aloe_vera_flower.jpg | aloe_vera_flower.webp |
| Crown of Thorns | crown_of_thorns.jpg | crown_of_thorns.webp |
| Madagascar Periwinkle | madagascar_periwinkle.jpg | madagascar_periwinkle.webp |
| Periwinkle | periwinkle.jpg | periwinkle.webp |
| Ixora | ixora.jpg | ixora.webp |
| Lantana | lantana.jpg | lantana.webp |
| Verbena | verbena.jpg | verbena.webp |
| Salvia | salvia.jpg | salvia.webp |
| Bee Balm | bee_balm.jpg | bee_balm.webp |
| Borage | borage.jpg | borage.webp |
| Nasturtium | nasturtium.jpg | nasturtium.webp |
| Hollyhock | hollyhock.jpg | hollyhock.webp |
| Mallow | mallow.jpg | mallow.webp |
| Hydrangea | hydrangea.jpg | hydrangea.webp |
| Lilac | lilac.jpg | lilac.webp |
| Wisteria | wisteria.jpg | wisteria.webp |
| Cherry Blossom | cherry_blossom.jpg | cherry_blossom.webp |
| Apple Blossom | apple_blossom.jpg | apple_blossom.webp |
| Almond Blossom | almond_blossom.jpg | almond_blossom.webp |
| Rhododendron | rhododendron.jpg | rhododendron.webp |
| Brahma Kamal | brahma_kamal.jpg | brahma_kamal.webp |
| Blue Poppy | blue_poppy.jpg | blue_poppy.webp |
| Ghost Orchid | ghost_orchid.jpg | ghost_orchid.webp |
| Lady Slipper Orchid | lady_slipper_orchid.jpg | lady_slipper_orchid.webp |
| Vanilla Orchid | vanilla_orchid.jpg | vanilla_orchid.webp |
| Corpse Flower | corpse_flower.jpg | corpse_flower.webp |
| Rafflesia | rafflesia.jpg | rafflesia.webp |
| Middlemist Red | middlemist_red.jpg | middlemist_red.webp |
| Chocolate Cosmos | chocolate_cosmos.jpg | chocolate_cosmos.webp |
| Flame Lily | flame_lily.jpg | flame_lily.webp |
| Statice | statice.jpg | statice.webp |
