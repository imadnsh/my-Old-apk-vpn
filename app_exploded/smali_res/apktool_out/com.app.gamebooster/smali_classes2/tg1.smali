.class public final enum Ltg1;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:Ltg1;

.field public static final enum c:Ltg1;

.field public static final enum d:Ltg1;

.field public static final enum e:Ltg1;

.field public static final enum f:Ltg1;

.field public static final enum g:Ltg1;

.field public static final enum h:Ltg1;

.field public static final synthetic i:[Ltg1;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, Ltg1;

    const-string v1, "OPERATIVE_EVENT_TYPE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Ltg1;-><init>(Ljava/lang/String;II)V

    new-instance v1, Ltg1;

    const-string v2, "OPERATIVE_EVENT_TYPE_SPECIFIED_BY_AD_PLAYER"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Ltg1;-><init>(Ljava/lang/String;II)V

    sput-object v1, Ltg1;->b:Ltg1;

    new-instance v2, Ltg1;

    const-string v3, "OPERATIVE_EVENT_TYPE_LOAD_ERROR"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Ltg1;-><init>(Ljava/lang/String;II)V

    sput-object v2, Ltg1;->c:Ltg1;

    new-instance v3, Ltg1;

    const-string v4, "OPERATIVE_EVENT_TYPE_SHOW_ERROR"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Ltg1;-><init>(Ljava/lang/String;II)V

    sput-object v3, Ltg1;->d:Ltg1;

    new-instance v4, Ltg1;

    const-string v5, "OPERATIVE_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, Ltg1;-><init>(Ljava/lang/String;II)V

    sput-object v4, Ltg1;->e:Ltg1;

    new-instance v5, Ltg1;

    const-string v6, "OPERATIVE_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, Ltg1;-><init>(Ljava/lang/String;II)V

    sput-object v5, Ltg1;->f:Ltg1;

    new-instance v6, Ltg1;

    const-string v7, "OPERATIVE_EVENT_TYPE_LOAD_SUCCESS"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8, v8}, Ltg1;-><init>(Ljava/lang/String;II)V

    sput-object v6, Ltg1;->g:Ltg1;

    new-instance v7, Ltg1;

    const/4 v8, 0x7

    const/4 v9, -0x1

    const-string v10, "UNRECOGNIZED"

    invoke-direct {v7, v10, v8, v9}, Ltg1;-><init>(Ljava/lang/String;II)V

    sput-object v7, Ltg1;->h:Ltg1;

    filled-new-array/range {v0 .. v7}, [Ltg1;

    move-result-object v0

    sput-object v0, Ltg1;->i:[Ltg1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Ltg1;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ltg1;
    .locals 1

    const-class v0, Ltg1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ltg1;

    return-object p0
.end method

.method public static values()[Ltg1;
    .locals 1

    sget-object v0, Ltg1;->i:[Ltg1;

    invoke-virtual {v0}, [Ltg1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ltg1;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, Ltg1;->h:Ltg1;

    if-eq p0, v0, :cond_0

    iget v0, p0, Ltg1;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
