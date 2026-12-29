.class public final Lqw;
.super LdB0;
.source "SourceFile"

# interfaces
.implements Lpw;


# instance fields
.field public final e:LnB0;


# direct methods
.method public constructor <init>(LnB0;)V
    .locals 0

    invoke-direct {p0}, LzR0;-><init>()V

    iput-object p1, p0, Lqw;->e:LnB0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)Z
    .locals 1

    invoke-virtual {p0}, LdB0;->h()LnB0;

    move-result-object v0

    invoke-virtual {v0, p1}, LnB0;->x(Ljava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public final i()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final j(Ljava/lang/Throwable;)V
    .locals 1

    iget-object p1, p0, Lqw;->e:LnB0;

    invoke-virtual {p0}, LdB0;->h()LnB0;

    move-result-object v0

    invoke-virtual {p1, v0}, LnB0;->t(Ljava/lang/Object;)Z

    return-void
.end method
