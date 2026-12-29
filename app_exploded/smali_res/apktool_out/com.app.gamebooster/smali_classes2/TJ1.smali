.class public abstract LTJ1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LSJ1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LXm1;

    const/16 v1, 0x32

    int-to-float v1, v1

    invoke-direct {v0, v1}, LXm1;-><init>(F)V

    new-instance v1, LSJ1;

    invoke-direct {v1, v0, v0, v0, v0}, LSJ1;-><init>(LDG;LDG;LDG;LDG;)V

    sput-object v1, LTJ1;->a:LSJ1;

    return-void
.end method

.method public static final a(F)LSJ1;
    .locals 1

    new-instance v0, LHV;

    invoke-direct {v0, p0}, LHV;-><init>(F)V

    new-instance p0, LSJ1;

    invoke-direct {p0, v0, v0, v0, v0}, LSJ1;-><init>(LDG;LDG;LDG;LDG;)V

    return-object p0
.end method

.method public static final b(FFFF)LSJ1;
    .locals 2

    new-instance v0, LSJ1;

    new-instance v1, LHV;

    invoke-direct {v1, p0}, LHV;-><init>(F)V

    new-instance p0, LHV;

    invoke-direct {p0, p1}, LHV;-><init>(F)V

    new-instance p1, LHV;

    invoke-direct {p1, p2}, LHV;-><init>(F)V

    new-instance p2, LHV;

    invoke-direct {p2, p3}, LHV;-><init>(F)V

    invoke-direct {v0, v1, p0, p1, p2}, LSJ1;-><init>(LDG;LDG;LDG;LDG;)V

    return-object v0
.end method
