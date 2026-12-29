.class public final enum Lmu1;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lay0;


# static fields
.field public static final synthetic b:[Lmu1;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lmu1;

    const-string v1, "FINAL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lmu1;-><init>(Ljava/lang/String;II)V

    new-instance v1, Lmu1;

    const-string v2, "OPEN"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Lmu1;-><init>(Ljava/lang/String;II)V

    new-instance v2, Lmu1;

    const-string v3, "ABSTRACT"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Lmu1;-><init>(Ljava/lang/String;II)V

    new-instance v3, Lmu1;

    const-string v4, "SEALED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Lmu1;-><init>(Ljava/lang/String;II)V

    filled-new-array {v0, v1, v2, v3}, [Lmu1;

    move-result-object v0

    sput-object v0, Lmu1;->b:[Lmu1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lmu1;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lmu1;
    .locals 1

    const-class v0, Lmu1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lmu1;

    return-object p0
.end method

.method public static values()[Lmu1;
    .locals 1

    sget-object v0, Lmu1;->b:[Lmu1;

    invoke-virtual {v0}, [Lmu1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lmu1;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    iget v0, p0, Lmu1;->a:I

    return v0
.end method
