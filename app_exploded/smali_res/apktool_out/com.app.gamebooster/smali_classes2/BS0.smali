.class public final LBS0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LBS0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LBS0;

    invoke-direct {v0}, LBS0;-><init>()V

    sput-object v0, LBS0;->a:LBS0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lln0;Lgn0;)LoS0;
    .locals 10

    const-string v0, "platformProvider"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "httpSender"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LoS0;

    new-instance v4, LbS0;

    invoke-direct {v4, p0}, LbS0;-><init>(Lln0;)V

    new-instance v5, LZR0;

    invoke-direct {v5, p0}, LZR0;-><init>(Lln0;)V

    const/16 v8, 0x30

    const/4 v9, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v1 .. v9}, LoS0;-><init>(Lln0;Lgn0;LbS0;LZR0;LSG;LJ40;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method
