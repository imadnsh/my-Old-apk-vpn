.class public final LFm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;
.implements LwE0;


# instance fields
.field public final synthetic a:Ljava/util/Iterator;

.field public final synthetic b:LHm;

.field public final synthetic c:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method public constructor <init>(Ljava/util/Iterator;LHm;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFm;->a:Ljava/util/Iterator;

    iput-object p2, p0, LFm;->b:LHm;

    iput-object p3, p0, LFm;->c:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 4

    new-instance v0, LGm;

    iget-object v1, p0, LFm;->b:LHm;

    iget-object v2, p0, LFm;->c:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v3, p0, LFm;->a:Ljava/util/Iterator;

    invoke-direct {v0, v3, v1, v2}, LGm;-><init>(Ljava/util/Iterator;LHm;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    return-object v0
.end method
