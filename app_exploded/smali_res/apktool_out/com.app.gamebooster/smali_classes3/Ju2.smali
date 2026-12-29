.class public abstract LJu2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "WorkConstraintsTracker"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "tagWithPrefix(\"WorkConstraintsTracker\")"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, LJu2;->a:Ljava/lang/String;

    return-void
.end method

.method public static final a(Lr11;Lpv2;LKG;LYd1;)LaB0;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Luh0;->c()LaB0;

    move-result-object v0

    invoke-virtual {p2, v0}, Lr0;->plus(LHG;)LHG;

    move-result-object p2

    invoke-static {p2}, LZI;->b(LHG;)LuF;

    move-result-object p2

    new-instance v1, LIu2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p3, v2}, LIu2;-><init>(Lr11;Lpv2;LYd1;LyF;)V

    const/4 p0, 0x3

    invoke-static {p2, v2, v2, v1, p0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-object v0
.end method
