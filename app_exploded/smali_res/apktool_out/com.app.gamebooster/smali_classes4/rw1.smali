.class public final synthetic Lrw1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/webkit/DownloadListener;


# instance fields
.field public final synthetic a:Lpw1;

.field public final synthetic b:Lcom/reactnativecommunity/webview/RNCWebViewManager;


# direct methods
.method public synthetic constructor <init>(Lpw1;Lcom/reactnativecommunity/webview/RNCWebViewManager;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lrw1;->a:Lpw1;

    iput-object p2, p0, Lrw1;->b:Lcom/reactnativecommunity/webview/RNCWebViewManager;

    return-void
.end method


# virtual methods
.method public final onDownloadStart(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 8

    iget-object v0, p0, Lrw1;->a:Lpw1;

    iget-object v1, p0, Lrw1;->b:Lcom/reactnativecommunity/webview/RNCWebViewManager;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-wide v6, p5

    invoke-static/range {v0 .. v7}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->a(Lpw1;Lcom/reactnativecommunity/webview/RNCWebViewManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method
