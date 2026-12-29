.class public final LHY;
.super Ljava/util/TimerTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:LDY;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(LDY;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LHY;->a:LDY;

    iput-object p2, p0, LHY;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, LHY;->a:LDY;

    iget-object v1, v0, LDY;->d:Ljava/util/ArrayList;

    iget-object v2, p0, LHY;->b:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, v0, LDY;->c:LF20;

    new-instance v1, LGY;

    invoke-direct {v1, v2}, LGY;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
