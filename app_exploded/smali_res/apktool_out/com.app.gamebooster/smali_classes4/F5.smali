.class public final LF5;
.super Ljava/lang/Object;


# instance fields
.field public final a:Lbm1;

.field public final b:Landroid/webkit/WebView;

.field public final c:Ljava/util/ArrayList;

.field public final d:Ljava/util/HashMap;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public final g:LG5;


# direct methods
.method public constructor <init>(Lbm1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;LG5;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LF5;->c:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LF5;->d:Ljava/util/HashMap;

    iput-object p1, p0, LF5;->a:Lbm1;

    iput-object p2, p0, LF5;->b:Landroid/webkit/WebView;

    iput-object p5, p0, LF5;->g:LG5;

    iput-object p3, p0, LF5;->f:Ljava/lang/String;

    iput-object p4, p0, LF5;->e:Ljava/lang/String;

    return-void
.end method
