.class public LMx2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "CityName"
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "ConnectionType"
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "CountryCode"
    .end annotation
.end field

.field private d:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "DNSResolver"
    .end annotation
.end field

.field private e:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "GeolocationAccuracy"
    .end annotation
.end field

.field private f:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "IPAddress"
    .end annotation
.end field

.field private g:Ljava/lang/Float;
    .annotation runtime LJQ1;
        value = "Latitude"
    .end annotation
.end field

.field private h:Ljava/lang/Float;
    .annotation runtime LJQ1;
        value = "Longitude"
    .end annotation
.end field

.field private i:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Platform"
    .end annotation
.end field

.field private j:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "ProbeID"
    .end annotation
.end field

.field private k:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Version"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, LMx2;->g:Ljava/lang/Float;

    return-void
.end method

.method public final b(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LMx2;->e:Ljava/lang/Integer;

    return-void
.end method

.method public final c(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LMx2;->a:Ljava/lang/String;

    return-void
.end method

.method public final d(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, LMx2;->h:Ljava/lang/Float;

    return-void
.end method

.method public final e(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LMx2;->b:Ljava/lang/String;

    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LMx2;->c:Ljava/lang/String;

    return-void
.end method

.method public final g(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LMx2;->d:Ljava/lang/String;

    return-void
.end method

.method public final h(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LMx2;->f:Ljava/lang/String;

    return-void
.end method

.method public final i()V
    .locals 1

    const-string v0, "Android"

    iput-object v0, p0, LMx2;->i:Ljava/lang/String;

    return-void
.end method

.method public final j(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LMx2;->j:Ljava/lang/String;

    return-void
.end method

.method public final k()V
    .locals 1

    const-string v0, "4.2.299"

    iput-object v0, p0, LMx2;->k:Ljava/lang/String;

    return-void
.end method
