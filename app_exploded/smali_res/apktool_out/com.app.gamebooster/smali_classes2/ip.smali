.class public final enum Lip;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final b:LV81;

.field public static final enum c:Lip;

.field public static final enum d:Lip;

.field public static final enum e:Lip;

.field public static final enum f:Lip;

.field public static final enum g:Lip;

.field public static final enum h:Lip;

.field public static final enum i:Lip;

.field public static final enum j:Lip;

.field public static final enum k:Lip;

.field public static final enum l:Lip;

.field public static final enum m:Lip;

.field public static final enum n:Lip;

.field public static final enum o:Lip;

.field public static final enum p:Lip;

.field public static final enum q:Lip;

.field public static final enum r:Lip;

.field public static final enum s:Lip;

.field public static final enum t:Lip;

.field public static final enum u:Lip;

.field public static final enum v:Lip;

.field public static final enum w:Lip;

.field public static final synthetic x:[Lip;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 24

    new-instance v1, Lip;

    const/16 v0, 0x8c

    const/16 v2, 0xf0

    invoke-static {v0, v2, v2, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v3

    const-string v4, "XLIGHT"

    const/4 v5, 0x0

    invoke-direct {v1, v4, v5, v3}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lip;->c:Lip;

    new-instance v3, Lip;

    const/16 v4, 0x2a

    const/16 v5, 0xff

    invoke-static {v4, v5, v5, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v4

    const-string v6, "LIGHT"

    const/4 v7, 0x1

    invoke-direct {v3, v6, v7, v4}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lip;->d:Lip;

    move-object v4, v3

    new-instance v3, Lip;

    const/16 v6, 0x1a

    const/16 v7, 0x16

    const/16 v8, 0x78

    invoke-static {v8, v6, v7, v7}, Landroid/graphics/Color;->argb(IIII)I

    move-result v6

    const-string v7, "DARK"

    const/4 v8, 0x2

    invoke-direct {v3, v7, v8, v6}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lip;->e:Lip;

    move-object v6, v4

    new-instance v4, Lip;

    const/16 v7, 0xa0

    const/16 v8, 0x23

    invoke-static {v7, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v9

    const-string v10, "EXTRA_DARK"

    const/4 v11, 0x3

    invoke-direct {v4, v10, v11, v9}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v4, Lip;->f:Lip;

    new-instance v9, Lip;

    const/4 v10, 0x4

    invoke-static {v8, v5, v5, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v5

    const-string v11, "REGULAR"

    invoke-direct {v9, v11, v10, v5}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v9, Lip;->g:Lip;

    move-object v5, v6

    new-instance v6, Lip;

    const/4 v10, 0x5

    invoke-static {v0, v2, v2, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v11

    const-string v12, "PROMINENT"

    invoke-direct {v6, v12, v10, v11}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v6, Lip;->h:Lip;

    new-instance v10, Lip;

    const/16 v11, 0x4b

    invoke-static {v11, v2, v2, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v12

    const-string v13, "SYSTEM_ULTRA_THIN_MATERIAL"

    const/4 v14, 0x6

    invoke-direct {v10, v13, v14, v12}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v10, Lip;->i:Lip;

    new-instance v12, Lip;

    const/4 v13, 0x7

    invoke-static {v11, v2, v2, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v11

    const-string v14, "SYSTEM_ULTRA_THIN_MATERIAL_LIGHT"

    invoke-direct {v12, v14, v13, v11}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v12, Lip;->j:Lip;

    move-object v11, v5

    move-object v5, v9

    new-instance v9, Lip;

    const/16 v13, 0x28

    const/16 v14, 0x41

    invoke-static {v14, v13, v13, v13}, Landroid/graphics/Color;->argb(IIII)I

    move-result v13

    const-string v15, "SYSTEM_ULTRA_THIN_MATERIAL_DARK"

    const/16 v7, 0x8

    invoke-direct {v9, v15, v7, v13}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v9, Lip;->k:Lip;

    move-object v7, v10

    new-instance v10, Lip;

    const/16 v13, 0x66

    invoke-static {v13, v2, v2, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v15

    const-string v14, "SYSTEM_THIN_MATERIAL"

    const/16 v0, 0x9

    invoke-direct {v10, v14, v0, v15}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v10, Lip;->l:Lip;

    move-object v0, v11

    new-instance v11, Lip;

    const/16 v14, 0xa

    invoke-static {v13, v2, v2, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    const-string v15, "SYSTEM_THIN_MATERIAL_LIGHT"

    invoke-direct {v11, v15, v14, v2}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v11, Lip;->m:Lip;

    move-object v2, v12

    new-instance v12, Lip;

    const/16 v14, 0xb

    invoke-static {v13, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v13

    const-string v15, "SYSTEM_THIN_MATERIAL_DARK"

    invoke-direct {v12, v15, v14, v13}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v12, Lip;->n:Lip;

    new-instance v13, Lip;

    const/16 v14, 0xf5

    const/16 v15, 0x8c

    invoke-static {v15, v14, v14, v14}, Landroid/graphics/Color;->argb(IIII)I

    move-result v8

    const-string v14, "SYSTEM_MATERIAL"

    const/16 v15, 0xc

    invoke-direct {v13, v14, v15, v8}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v13, Lip;->o:Lip;

    new-instance v14, Lip;

    const/16 v8, 0xf5

    const/16 v15, 0x8c

    invoke-static {v15, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v8

    const-string v15, "SYSTEM_MATERIAL_LIGHT"

    move-object/from16 v20, v0

    const/16 v0, 0xd

    invoke-direct {v14, v15, v0, v8}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v14, Lip;->p:Lip;

    new-instance v15, Lip;

    const/16 v0, 0xd7

    const/16 v8, 0x3c

    move-object/from16 v19, v1

    const/16 v1, 0x41

    invoke-static {v0, v1, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v0

    const-string v1, "SYSTEM_MATERIAL_DARK"

    const/16 v8, 0xe

    invoke-direct {v15, v1, v8, v0}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v15, Lip;->q:Lip;

    new-instance v0, Lip;

    const/16 v1, 0xd2

    const/16 v8, 0xf8

    move-object/from16 v17, v2

    invoke-static {v1, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    const-string v1, "SYSTEM_THICK_MATERIAL"

    const/16 v8, 0xf

    invoke-direct {v0, v1, v8, v2}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lip;->r:Lip;

    new-instance v1, Lip;

    const/16 v2, 0xf8

    const/16 v8, 0xd2

    invoke-static {v8, v2, v2, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v8

    const-string v2, "SYSTEM_THICK_MATERIAL_LIGHT"

    move-object/from16 v23, v0

    const/16 v0, 0x10

    invoke-direct {v1, v2, v0, v8}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lip;->s:Lip;

    new-instance v0, Lip;

    const/16 v2, 0x23

    const/16 v8, 0xa0

    invoke-static {v8, v2, v2, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    const-string v8, "SYSTEM_THICK_MATERIAL_DARK"

    move-object/from16 v18, v1

    const/16 v1, 0x11

    invoke-direct {v0, v8, v1, v2}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lip;->t:Lip;

    new-instance v1, Lip;

    const/16 v2, 0xa5

    const/16 v8, 0xf8

    move-object/from16 v16, v0

    invoke-static {v2, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v0

    const-string v2, "SYSTEM_CHROME_MATERIAL"

    const/16 v8, 0x12

    invoke-direct {v1, v2, v8, v0}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lip;->u:Lip;

    new-instance v0, Lip;

    const/16 v2, 0xa5

    const/16 v8, 0xf8

    invoke-static {v2, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    const-string v8, "SYSTEM_CHROME_MATERIAL_LIGHT"

    move-object/from16 v22, v1

    const/16 v1, 0x13

    invoke-direct {v0, v8, v1, v2}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lip;->v:Lip;

    new-instance v1, Lip;

    const/16 v2, 0x64

    const/16 v8, 0x20

    invoke-static {v2, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    const-string v8, "SYSTEM_CHROME_MATERIAL_DARK"

    move-object/from16 v21, v0

    const/16 v0, 0x14

    invoke-direct {v1, v8, v0, v2}, Lip;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lip;->w:Lip;

    move-object/from16 v8, v17

    move-object/from16 v17, v18

    move-object/from16 v2, v20

    move-object/from16 v20, v21

    move-object/from16 v21, v1

    move-object/from16 v18, v16

    move-object/from16 v1, v19

    move-object/from16 v19, v22

    move-object/from16 v16, v23

    filled-new-array/range {v1 .. v21}, [Lip;

    move-result-object v0

    sput-object v0, Lip;->x:[Lip;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    new-instance v0, LV81;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LV81;-><init>(I)V

    sput-object v0, Lip;->b:LV81;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lip;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lip;
    .locals 1

    const-class v0, Lip;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lip;

    return-object p0
.end method

.method public static values()[Lip;
    .locals 1

    sget-object v0, Lip;->x:[Lip;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lip;

    return-object v0
.end method
