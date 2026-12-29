.class public abstract Lnt2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final DISPATCH_MODE_CONTINUE_ON_SUBTREE:I = 0x1

.field public static final DISPATCH_MODE_STOP:I


# instance fields
.field mDispachedInsets:LQt2;

.field private final mDispatchMode:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lnt2;->mDispatchMode:I

    return-void
.end method


# virtual methods
.method public final getDispatchMode()I
    .locals 1

    iget v0, p0, Lnt2;->mDispatchMode:I

    return v0
.end method

.method public onEnd(Lut2;)V
    .locals 0

    return-void
.end method

.method public onPrepare(Lut2;)V
    .locals 0

    return-void
.end method

.method public abstract onProgress(LQt2;Ljava/util/List;)LQt2;
.end method

.method public onStart(Lut2;Lmt2;)Lmt2;
    .locals 0

    return-object p2
.end method
