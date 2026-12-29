.class public abstract LDO;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ler0;

.field public static final b:Ler0;

.field public static final c:Ler0;

.field public static final d:Ler0;

.field public static final e:Ler0;

.field public static final f:Ler0;

.field public static final g:Ler0;

.field public static final h:Ler0;

.field public static final i:Ler0;

.field public static final j:Ler0;

.field public static final k:Ler0;

.field public static final l:Ler0;

.field public static final m:Ler0;

.field public static final n:Ler0;

.field public static final o:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v0, Ler0;

    const-string v1, "JPEG"

    const-string v2, "jpeg"

    invoke-direct {v0, v1, v2}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, LDO;->a:Ler0;

    new-instance v1, Ler0;

    const-string v2, "PNG"

    const-string v3, "png"

    invoke-direct {v1, v2, v3}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v1, LDO;->b:Ler0;

    new-instance v2, Ler0;

    const-string v3, "GIF"

    const-string v4, "gif"

    invoke-direct {v2, v3, v4}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v2, LDO;->c:Ler0;

    new-instance v3, Ler0;

    const-string v4, "BMP"

    const-string v5, "bmp"

    invoke-direct {v3, v4, v5}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v3, LDO;->d:Ler0;

    new-instance v4, Ler0;

    const-string v5, "ICO"

    const-string v6, "ico"

    invoke-direct {v4, v5, v6}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v4, LDO;->e:Ler0;

    new-instance v5, Ler0;

    const-string v6, "WEBP_SIMPLE"

    const-string v7, "webp"

    invoke-direct {v5, v6, v7}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v5, LDO;->f:Ler0;

    new-instance v6, Ler0;

    const-string v8, "WEBP_LOSSLESS"

    invoke-direct {v6, v8, v7}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v6, LDO;->g:Ler0;

    move-object v8, v7

    new-instance v7, Ler0;

    const-string v9, "WEBP_EXTENDED"

    invoke-direct {v7, v9, v8}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v7, LDO;->h:Ler0;

    move-object v9, v8

    new-instance v8, Ler0;

    const-string v10, "WEBP_EXTENDED_WITH_ALPHA"

    invoke-direct {v8, v10, v9}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v8, LDO;->i:Ler0;

    move-object v10, v9

    new-instance v9, Ler0;

    const-string v11, "WEBP_ANIMATED"

    invoke-direct {v9, v11, v10}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v9, LDO;->j:Ler0;

    new-instance v10, Ler0;

    const-string v11, "HEIF"

    const-string v12, "heif"

    invoke-direct {v10, v11, v12}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v10, LDO;->k:Ler0;

    new-instance v11, Ler0;

    const-string v12, "DNG"

    const-string v13, "dng"

    invoke-direct {v11, v12, v13}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v11, LDO;->l:Ler0;

    new-instance v11, Ler0;

    const-string v12, "BINARY_XML"

    const-string/jumbo v13, "xml"

    invoke-direct {v11, v12, v13}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v11, LDO;->m:Ler0;

    new-instance v12, Ler0;

    const-string v13, "AVIF"

    const-string v14, "avif"

    invoke-direct {v12, v13, v14}, Ler0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sput-object v12, LDO;->n:Ler0;

    filled-new-array/range {v0 .. v12}, [Ler0;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LDO;->o:Ljava/util/List;

    return-void
.end method
