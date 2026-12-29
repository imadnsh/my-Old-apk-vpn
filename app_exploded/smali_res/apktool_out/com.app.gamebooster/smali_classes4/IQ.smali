.class public final LIQ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Ljava/lang/String;


# instance fields
.field public final a:LEi0;

.field public final b:LO5;

.field public final c:LCy;

.field public final d:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DelayedWorkTracker"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LIQ;->e:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LEi0;LO5;Ltd1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIQ;->a:LEi0;

    iput-object p2, p0, LIQ;->b:LO5;

    iput-object p3, p0, LIQ;->c:LCy;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LIQ;->d:Ljava/util/HashMap;

    return-void
.end method
