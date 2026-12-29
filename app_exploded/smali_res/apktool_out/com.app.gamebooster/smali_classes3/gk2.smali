.class public final enum Lgk2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lgk2;

.field public static final enum c:Lgk2;

.field public static final enum d:Lgk2;

.field public static final enum e:Lgk2;

.field public static final synthetic f:[Lgk2;


# instance fields
.field public final a:Lo41;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lgk2;

    const-string v1, "kotlin/UByteArray"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Lfk0;->J(Ljava/lang/String;Z)Lkx;

    move-result-object v1

    const-string v3, "UBYTEARRAY"

    invoke-direct {v0, v3, v2, v1}, Lgk2;-><init>(Ljava/lang/String;ILkx;)V

    sput-object v0, Lgk2;->b:Lgk2;

    new-instance v1, Lgk2;

    const-string v3, "kotlin/UShortArray"

    invoke-static {v3, v2}, Lfk0;->J(Ljava/lang/String;Z)Lkx;

    move-result-object v3

    const-string v4, "USHORTARRAY"

    const/4 v5, 0x1

    invoke-direct {v1, v4, v5, v3}, Lgk2;-><init>(Ljava/lang/String;ILkx;)V

    sput-object v1, Lgk2;->c:Lgk2;

    new-instance v3, Lgk2;

    const-string v4, "kotlin/UIntArray"

    invoke-static {v4, v2}, Lfk0;->J(Ljava/lang/String;Z)Lkx;

    move-result-object v4

    const-string v5, "UINTARRAY"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v4}, Lgk2;-><init>(Ljava/lang/String;ILkx;)V

    sput-object v3, Lgk2;->d:Lgk2;

    new-instance v4, Lgk2;

    const-string v5, "kotlin/ULongArray"

    invoke-static {v5, v2}, Lfk0;->J(Ljava/lang/String;Z)Lkx;

    move-result-object v2

    const-string v5, "ULONGARRAY"

    const/4 v6, 0x3

    invoke-direct {v4, v5, v6, v2}, Lgk2;-><init>(Ljava/lang/String;ILkx;)V

    sput-object v4, Lgk2;->e:Lgk2;

    filled-new-array {v0, v1, v3, v4}, [Lgk2;

    move-result-object v0

    sput-object v0, Lgk2;->f:[Lgk2;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILkx;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p3}, Lkx;->f()Lo41;

    move-result-object p1

    iput-object p1, p0, Lgk2;->a:Lo41;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lgk2;
    .locals 1

    const-class v0, Lgk2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lgk2;

    return-object p0
.end method

.method public static values()[Lgk2;
    .locals 1

    sget-object v0, Lgk2;->f:[Lgk2;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lgk2;

    return-object v0
.end method
