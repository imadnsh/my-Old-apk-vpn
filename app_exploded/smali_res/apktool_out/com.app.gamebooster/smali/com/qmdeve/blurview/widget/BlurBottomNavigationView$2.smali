.class Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$2;
.super LBo2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->setViewPager2Listener(LGo2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;


# direct methods
.method public constructor <init>(Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$2;->this$0:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPageSelected(I)V
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView$2;->this$0:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->setSelectedTab(I)V

    return-void
.end method
