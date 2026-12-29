.class public Lcom/swmansion/reanimated/keyboard/KeyboardWorkletWrapper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LkV;
.end annotation


# instance fields
.field private final mHybridData:Lcom/facebook/jni/HybridData;
    .annotation build LkV;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/facebook/jni/HybridData;)V
    .locals 0
    .annotation build LkV;
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/reanimated/keyboard/KeyboardWorkletWrapper;->mHybridData:Lcom/facebook/jni/HybridData;

    return-void
.end method


# virtual methods
.method public native invoke(II)V
.end method
