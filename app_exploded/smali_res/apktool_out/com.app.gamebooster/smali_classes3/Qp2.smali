.class public final LQp2;
.super LRp2;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LQp2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LuZ1;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LuZ1;-><init>(I)V

    sput-object v0, LQp2;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method
