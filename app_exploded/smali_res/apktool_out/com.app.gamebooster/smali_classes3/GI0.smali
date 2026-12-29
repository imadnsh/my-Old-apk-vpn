.class public final LGI0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYm0;


# instance fields
.field public final a:Lqt1;

.field public final b:LHI0;


# direct methods
.method public constructor <init>(Lqt1;)V
    .locals 2

    const-string v0, "_propertiesModelStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGI0;->a:Lqt1;

    new-instance p1, LHI0;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p1, v0, v1, v0}, LHI0;-><init>(Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, LGI0;->b:LHI0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LGI0;->a:Lqt1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, Lpt1;

    invoke-virtual {v0}, Lpt1;->getLanguage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, LGI0;->b:LHI0;

    invoke-virtual {v0}, LHI0;->a()Ljava/lang/String;

    move-result-object v0

    :cond_0
    return-object v0
.end method
