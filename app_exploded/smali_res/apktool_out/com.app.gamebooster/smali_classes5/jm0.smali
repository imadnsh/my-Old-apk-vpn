.class public final Ljm0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljm0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljm0;

    invoke-direct {v0}, Ljm0;-><init>()V

    sput-object v0, Ljm0;->a:Ljm0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "local-"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static b(Ljava/lang/String;)Z
    .locals 2

    const-string v0, "id"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "local-"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method
