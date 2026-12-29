.class public final Lio/sentry/b1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/f0;


# static fields
.field public static final b:Lio/sentry/b1;


# instance fields
.field public final a:Lio/sentry/util/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/b1;

    invoke-direct {v0}, Lio/sentry/b1;-><init>()V

    sput-object v0, Lio/sentry/b1;->b:Lio/sentry/b1;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/util/f;

    new-instance v1, Lio/sentry/B0;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v0, v1}, Lio/sentry/util/f;-><init>(Lio/sentry/util/e;)V

    iput-object v0, p0, Lio/sentry/b1;->a:Lio/sentry/util/f;

    return-void
.end method


# virtual methods
.method public final A(Lio/sentry/r0;)V
    .locals 0

    return-void
.end method

.method public final B()Ljava/util/List;
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0
.end method

.method public final C()Lio/sentry/protocol/I;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final E()V
    .locals 0

    return-void
.end method

.method public final F(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final G()Lio/sentry/featureflags/c;
    .locals 1

    sget-object v0, Lio/sentry/featureflags/d;->a:Lio/sentry/featureflags/d;

    return-object v0
.end method

.method public final H(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final I()Lio/sentry/f3;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final J()Lio/sentry/t2;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final K(LyQ;)V
    .locals 0

    return-void
.end method

.method public final L()LyQ;
    .locals 2

    new-instance v0, LyQ;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LyQ;-><init>(I)V

    return-object v0
.end method

.method public final M(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final N()Lio/sentry/k0;
    .locals 1

    sget-object v0, Lio/sentry/f1;->a:Lio/sentry/f1;

    return-object v0
.end method

.method public final O(Lio/sentry/W1;)V
    .locals 0

    return-void
.end method

.method public final P(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final Q()Ljava/util/List;
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0
.end method

.method public final R(Lio/sentry/k2;)V
    .locals 0

    return-void
.end method

.method public final S()V
    .locals 0

    return-void
.end method

.method public final T(Lio/sentry/D1;)LyQ;
    .locals 1

    new-instance p1, LyQ;

    const/4 v0, 0x6

    invoke-direct {p1, v0}, LyQ;-><init>(I)V

    return-object p1
.end method

.method public final U(Lio/sentry/F1;)V
    .locals 0

    return-void
.end method

.method public final V(Lio/sentry/protocol/w;)V
    .locals 0

    return-void
.end method

.method public final W()Ljava/util/List;
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0
.end method

.method public final a()Lio/sentry/protocol/r;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final c()Lio/sentry/p0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final clear()V
    .locals 0

    return-void
.end method

.method public final clone()Lio/sentry/f0;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/b1;->b:Lio/sentry/b1;

    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1

    .line 2
    sget-object v0, Lio/sentry/b1;->b:Lio/sentry/b1;

    return-object v0
.end method

.method public final e(Lio/sentry/g;)V
    .locals 0

    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 0

    return-void
.end method

.method public final getAttributes()Ljava/util/Map;
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    return-object v0
.end method

.method public final getExtras()Ljava/util/Map;
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    return-object v0
.end method

.method public final getFeatureFlags()Lio/sentry/protocol/j;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getScreen()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final h(Lio/sentry/g;Lio/sentry/L;)V
    .locals 0

    return-void
.end method

.method public final i(Ljava/util/List;)V
    .locals 0

    return-void
.end method

.method public final j()Lio/sentry/U2;
    .locals 1

    iget-object v0, p0, Lio/sentry/b1;->a:Lio/sentry/util/f;

    invoke-virtual {v0}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/U2;

    return-object v0
.end method

.method public final k(Lio/sentry/protocol/I;)V
    .locals 0

    return-void
.end method

.method public final l()Lio/sentry/r0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final n()Lio/sentry/f3;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final p()Lio/sentry/protocol/w;
    .locals 1

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0
.end method

.method public final q(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final r(Lio/sentry/protocol/w;)V
    .locals 0

    return-void
.end method

.method public final s()Lio/sentry/internal/debugmeta/c;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final t()Ljava/util/Queue;
    .locals 1

    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    return-object v0
.end method

.method public final u(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final v(Lio/sentry/E1;)Lio/sentry/f3;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final w()Ljava/util/Map;
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    return-object v0
.end method

.method public final x()V
    .locals 0

    return-void
.end method

.method public final y()Ljava/util/List;
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0
.end method

.method public final z()Lio/sentry/protocol/e;
    .locals 1

    new-instance v0, Lio/sentry/protocol/e;

    invoke-direct {v0}, Lio/sentry/protocol/e;-><init>()V

    return-object v0
.end method
