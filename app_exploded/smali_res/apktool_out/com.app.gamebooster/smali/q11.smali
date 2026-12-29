.class public final Lq11;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LRc1;

.field public final c:Ljava/util/Map;

.field public final d:Ljava/util/Map;

.field public final e:Ljava/util/List;

.field public final f:Ljava/util/LinkedHashMap;

.field public final g:Lty2;


# direct methods
.method public constructor <init>(Ljava/lang/String;LRc1;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)V
    .locals 1

    const-string v0, "viewManagerDefinitions"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventListeners"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "classData"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq11;->a:Ljava/lang/String;

    iput-object p2, p0, Lq11;->b:LRc1;

    iput-object p3, p0, Lq11;->c:Ljava/util/Map;

    iput-object p4, p0, Lq11;->d:Ljava/util/Map;

    iput-object p5, p0, Lq11;->e:Ljava/util/List;

    iget-object p1, p2, LRc1;->c:Ljava/util/LinkedHashMap;

    iput-object p1, p0, Lq11;->f:Ljava/util/LinkedHashMap;

    iget-object p1, p2, LRc1;->d:Lty2;

    iput-object p1, p0, Lq11;->g:Lty2;

    invoke-virtual {p2}, LRc1;->a()LaD;

    return-void
.end method
