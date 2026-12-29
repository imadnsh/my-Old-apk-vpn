.class public final enum Lsd2;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:Lsd2;

.field public static final enum c:Lsd2;

.field public static final enum d:Lsd2;

.field public static final enum e:Lsd2;

.field public static final enum f:Lsd2;

.field public static final synthetic g:[Lsd2;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, Lsd2;

    const-string v1, "TRANSACTION_STATE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lsd2;-><init>(Ljava/lang/String;II)V

    new-instance v1, Lsd2;

    const-string v2, "TRANSACTION_STATE_PENDING"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Lsd2;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lsd2;->b:Lsd2;

    new-instance v2, Lsd2;

    const-string v3, "TRANSACTION_STATE_PURCHASED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Lsd2;-><init>(Ljava/lang/String;II)V

    sput-object v2, Lsd2;->c:Lsd2;

    new-instance v3, Lsd2;

    const-string v4, "TRANSACTION_STATE_FAILED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Lsd2;-><init>(Ljava/lang/String;II)V

    new-instance v4, Lsd2;

    const-string v5, "TRANSACTION_STATE_RESTORED"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, Lsd2;-><init>(Ljava/lang/String;II)V

    new-instance v5, Lsd2;

    const-string v6, "TRANSACTION_STATE_DEFERRED"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, Lsd2;-><init>(Ljava/lang/String;II)V

    sput-object v5, Lsd2;->d:Lsd2;

    new-instance v6, Lsd2;

    const-string v7, "TRANSACTION_STATE_CANCELED"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8, v8}, Lsd2;-><init>(Ljava/lang/String;II)V

    sput-object v6, Lsd2;->e:Lsd2;

    new-instance v7, Lsd2;

    const/4 v8, 0x7

    const/4 v9, -0x1

    const-string v10, "UNRECOGNIZED"

    invoke-direct {v7, v10, v8, v9}, Lsd2;-><init>(Ljava/lang/String;II)V

    sput-object v7, Lsd2;->f:Lsd2;

    filled-new-array/range {v0 .. v7}, [Lsd2;

    move-result-object v0

    sput-object v0, Lsd2;->g:[Lsd2;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lsd2;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lsd2;
    .locals 1

    const-class v0, Lsd2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lsd2;

    return-object p0
.end method

.method public static values()[Lsd2;
    .locals 1

    sget-object v0, Lsd2;->g:[Lsd2;

    invoke-virtual {v0}, [Lsd2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lsd2;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, Lsd2;->f:Lsd2;

    if-eq p0, v0, :cond_0

    iget v0, p0, Lsd2;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
