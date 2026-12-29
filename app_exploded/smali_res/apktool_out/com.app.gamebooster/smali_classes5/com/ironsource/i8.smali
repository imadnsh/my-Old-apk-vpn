.class public final enum Lcom/ironsource/i8;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/i8$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/ironsource/i8;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Lcom/ironsource/i8$a;

.field public static final enum c:Lcom/ironsource/i8;

.field public static final enum d:Lcom/ironsource/i8;

.field public static final enum e:Lcom/ironsource/i8;

.field private static final synthetic f:[Lcom/ironsource/i8;

.field private static final synthetic g:Lkotlin/enums/EnumEntries;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/ironsource/i8;

    const-string v1, "UnknownProvider"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/i8;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/i8;->c:Lcom/ironsource/i8;

    new-instance v0, Lcom/ironsource/i8;

    const-string v1, "DeliverySonic"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/i8;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/i8;->d:Lcom/ironsource/i8;

    new-instance v0, Lcom/ironsource/i8;

    const/4 v1, 0x2

    const/4 v2, 0x3

    const-string v3, "MarketPlaceISX"

    invoke-direct {v0, v3, v1, v2}, Lcom/ironsource/i8;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/i8;->e:Lcom/ironsource/i8;

    invoke-static {}, Lcom/ironsource/i8;->a()[Lcom/ironsource/i8;

    move-result-object v0

    sput-object v0, Lcom/ironsource/i8;->f:[Lcom/ironsource/i8;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lcom/ironsource/i8;->g:Lkotlin/enums/EnumEntries;

    new-instance v0, Lcom/ironsource/i8$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/i8$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/i8;->b:Lcom/ironsource/i8$a;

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

    iput p3, p0, Lcom/ironsource/i8;->a:I

    return-void
.end method

.method private static final synthetic a()[Lcom/ironsource/i8;
    .locals 3

    sget-object v0, Lcom/ironsource/i8;->c:Lcom/ironsource/i8;

    sget-object v1, Lcom/ironsource/i8;->d:Lcom/ironsource/i8;

    sget-object v2, Lcom/ironsource/i8;->e:Lcom/ironsource/i8;

    filled-new-array {v0, v1, v2}, [Lcom/ironsource/i8;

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

    sget-object v0, Lcom/ironsource/i8;->g:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/ironsource/i8;
    .locals 1

    const-class v0, Lcom/ironsource/i8;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/ironsource/i8;

    return-object p0
.end method

.method public static values()[Lcom/ironsource/i8;
    .locals 1

    sget-object v0, Lcom/ironsource/i8;->f:[Lcom/ironsource/i8;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/ironsource/i8;

    return-object v0
.end method


# virtual methods
.method public final c()I
    .locals 1

    iget v0, p0, Lcom/ironsource/i8;->a:I

    return v0
.end method
