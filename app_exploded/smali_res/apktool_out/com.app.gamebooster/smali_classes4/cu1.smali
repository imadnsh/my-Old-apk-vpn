.class public final enum Lcu1;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lay0;


# static fields
.field public static final enum b:Lcu1;

.field public static final enum c:Lcu1;

.field public static final enum d:Lcu1;

.field public static final synthetic e:[Lcu1;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lcu1;

    const-string v1, "AT_MOST_ONCE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lcu1;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcu1;->b:Lcu1;

    new-instance v1, Lcu1;

    const-string v2, "EXACTLY_ONCE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Lcu1;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lcu1;->c:Lcu1;

    new-instance v2, Lcu1;

    const-string v3, "AT_LEAST_ONCE"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Lcu1;-><init>(Ljava/lang/String;II)V

    sput-object v2, Lcu1;->d:Lcu1;

    filled-new-array {v0, v1, v2}, [Lcu1;

    move-result-object v0

    sput-object v0, Lcu1;->e:[Lcu1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lcu1;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcu1;
    .locals 1

    const-class v0, Lcu1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcu1;

    return-object p0
.end method

.method public static values()[Lcu1;
    .locals 1

    sget-object v0, Lcu1;->e:[Lcu1;

    invoke-virtual {v0}, [Lcu1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcu1;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    iget v0, p0, Lcu1;->a:I

    return v0
.end method
