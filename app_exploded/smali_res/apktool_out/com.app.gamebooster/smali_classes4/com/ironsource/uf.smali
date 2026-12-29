.class public final enum Lcom/ironsource/uf;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/uf$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/ironsource/uf;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lcom/ironsource/uf$a;

.field public static final enum c:Lcom/ironsource/uf;

.field public static final enum d:Lcom/ironsource/uf;

.field public static final enum e:Lcom/ironsource/uf;

.field private static final synthetic f:[Lcom/ironsource/uf;

.field private static final synthetic g:Lkotlin/enums/EnumEntries;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/ironsource/uf;

    const-string v1, "Off"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/uf;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/uf;->c:Lcom/ironsource/uf;

    new-instance v0, Lcom/ironsource/uf;

    const-string v1, "CurrentlyLoadedAds"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/uf;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/uf;->d:Lcom/ironsource/uf;

    new-instance v0, Lcom/ironsource/uf;

    const-string v1, "CurrentlyLoadedAdsAndFullHistory"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/uf;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/uf;->e:Lcom/ironsource/uf;

    invoke-static {}, Lcom/ironsource/uf;->a()[Lcom/ironsource/uf;

    move-result-object v0

    sput-object v0, Lcom/ironsource/uf;->f:[Lcom/ironsource/uf;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lcom/ironsource/uf;->g:Lkotlin/enums/EnumEntries;

    new-instance v0, Lcom/ironsource/uf$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/uf$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/uf;->b:Lcom/ironsource/uf$a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lcom/ironsource/uf;->a:I

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/uf;)I
    .locals 0

    .line 2
    iget p0, p0, Lcom/ironsource/uf;->a:I

    return p0
.end method

.method private static final synthetic a()[Lcom/ironsource/uf;
    .locals 3

    .line 1
    sget-object v0, Lcom/ironsource/uf;->c:Lcom/ironsource/uf;

    sget-object v1, Lcom/ironsource/uf;->d:Lcom/ironsource/uf;

    sget-object v2, Lcom/ironsource/uf;->e:Lcom/ironsource/uf;

    filled-new-array {v0, v1, v2}, [Lcom/ironsource/uf;

    move-result-object v0

    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries;"
        }
    .end annotation

    sget-object v0, Lcom/ironsource/uf;->g:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/ironsource/uf;
    .locals 1

    const-class v0, Lcom/ironsource/uf;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/ironsource/uf;

    return-object p0
.end method

.method public static values()[Lcom/ironsource/uf;
    .locals 1

    sget-object v0, Lcom/ironsource/uf;->f:[Lcom/ironsource/uf;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/ironsource/uf;

    return-object v0
.end method


# virtual methods
.method public final c()I
    .locals 1

    iget v0, p0, Lcom/ironsource/uf;->a:I

    return v0
.end method
