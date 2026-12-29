.class public final enum LNS;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:LNS;

.field public static final enum c:LNS;

.field public static final enum d:LNS;

.field public static final enum e:LNS;

.field public static final synthetic f:[LNS;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LNS;

    const-string v1, "DEVELOPER_CONSENT_CHOICE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LNS;-><init>(Ljava/lang/String;II)V

    sput-object v0, LNS;->b:LNS;

    new-instance v1, LNS;

    const-string v2, "DEVELOPER_CONSENT_CHOICE_TRUE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LNS;-><init>(Ljava/lang/String;II)V

    sput-object v1, LNS;->c:LNS;

    new-instance v2, LNS;

    const-string v3, "DEVELOPER_CONSENT_CHOICE_FALSE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LNS;-><init>(Ljava/lang/String;II)V

    sput-object v2, LNS;->d:LNS;

    new-instance v3, LNS;

    const/4 v4, 0x3

    const/4 v5, -0x1

    const-string v6, "UNRECOGNIZED"

    invoke-direct {v3, v6, v4, v5}, LNS;-><init>(Ljava/lang/String;II)V

    sput-object v3, LNS;->e:LNS;

    filled-new-array {v0, v1, v2, v3}, [LNS;

    move-result-object v0

    sput-object v0, LNS;->f:[LNS;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LNS;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LNS;
    .locals 1

    const-class v0, LNS;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LNS;

    return-object p0
.end method

.method public static values()[LNS;
    .locals 1

    sget-object v0, LNS;->f:[LNS;

    invoke-virtual {v0}, [LNS;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LNS;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, LNS;->e:LNS;

    if-eq p0, v0, :cond_0

    iget v0, p0, LNS;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
