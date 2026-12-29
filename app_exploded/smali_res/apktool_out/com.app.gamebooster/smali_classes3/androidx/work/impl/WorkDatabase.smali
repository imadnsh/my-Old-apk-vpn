.class public abstract Landroidx/work/impl/WorkDatabase;
.super LuJ1;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroidx/work/impl/WorkDatabase;",
        "LuJ1;",
        "<init>",
        "()V",
        "Companion",
        "Mu2",
        "work-runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:LMu2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LMu2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/work/impl/WorkDatabase;->Companion:LMu2;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, LuJ1;-><init>()V

    return-void
.end method

.method public static final create(Landroid/content/Context;Ljava/util/concurrent/Executor;LCy;Z)Landroidx/work/impl/WorkDatabase;
    .locals 1

    sget-object v0, Landroidx/work/impl/WorkDatabase;->Companion:LMu2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, p1, p2, p3}, LMu2;->a(Landroid/content/Context;Ljava/util/concurrent/Executor;LCy;Z)Landroidx/work/impl/WorkDatabase;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract dependencyDao()LhR;
.end method

.method public abstract preferenceDao()LUq1;
.end method

.method public abstract systemIdInfoDao()LJ42;
.end method

.method public abstract workNameDao()Lgv2;
.end method

.method public abstract workProgressDao()Liv2;
.end method

.method public abstract workSpecDao()Lqv2;
.end method

.method public abstract workTagDao()Luv2;
.end method
