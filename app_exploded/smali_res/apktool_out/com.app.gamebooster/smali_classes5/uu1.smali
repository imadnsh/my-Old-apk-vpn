.class public final enum Luu1;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lay0;


# static fields
.field public static final enum b:Luu1;

.field public static final enum c:Luu1;

.field public static final enum d:Luu1;

.field public static final synthetic e:[Luu1;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Luu1;

    const-string v1, "CLASS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Luu1;-><init>(Ljava/lang/String;II)V

    sput-object v0, Luu1;->b:Luu1;

    new-instance v1, Luu1;

    const-string v2, "PACKAGE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Luu1;-><init>(Ljava/lang/String;II)V

    sput-object v1, Luu1;->c:Luu1;

    new-instance v2, Luu1;

    const-string v3, "LOCAL"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Luu1;-><init>(Ljava/lang/String;II)V

    sput-object v2, Luu1;->d:Luu1;

    filled-new-array {v0, v1, v2}, [Luu1;

    move-result-object v0

    sput-object v0, Luu1;->e:[Luu1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Luu1;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Luu1;
    .locals 1

    const-class v0, Luu1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Luu1;

    return-object p0
.end method

.method public static values()[Luu1;
    .locals 1

    sget-object v0, Luu1;->e:[Luu1;

    invoke-virtual {v0}, [Luu1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Luu1;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    iget v0, p0, Luu1;->a:I

    return v0
.end method
