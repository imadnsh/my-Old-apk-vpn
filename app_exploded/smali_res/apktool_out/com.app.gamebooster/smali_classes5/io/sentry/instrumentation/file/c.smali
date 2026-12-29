.class public final synthetic Lio/sentry/instrumentation/file/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/instrumentation/file/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:[B

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Ljava/io/Closeable;


# direct methods
.method public synthetic constructor <init>(Ljava/io/Closeable;[BIII)V
    .locals 0

    iput p5, p0, Lio/sentry/instrumentation/file/c;->a:I

    iput-object p1, p0, Lio/sentry/instrumentation/file/c;->e:Ljava/io/Closeable;

    iput-object p2, p0, Lio/sentry/instrumentation/file/c;->b:[B

    iput p3, p0, Lio/sentry/instrumentation/file/c;->c:I

    iput p4, p0, Lio/sentry/instrumentation/file/c;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lio/sentry/instrumentation/file/c;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/instrumentation/file/c;->e:Ljava/io/Closeable;

    check-cast v0, Lio/sentry/instrumentation/file/e;

    iget-object v0, v0, Lio/sentry/instrumentation/file/e;->a:Ljava/io/FileOutputStream;

    iget-object v1, p0, Lio/sentry/instrumentation/file/c;->b:[B

    iget v2, p0, Lio/sentry/instrumentation/file/c;->c:I

    iget v3, p0, Lio/sentry/instrumentation/file/c;->d:I

    invoke-virtual {v0, v1, v2, v3}, Ljava/io/FileOutputStream;->write([BII)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/instrumentation/file/c;->e:Ljava/io/Closeable;

    check-cast v0, Lio/sentry/instrumentation/file/d;

    iget v1, p0, Lio/sentry/instrumentation/file/c;->d:I

    iget-object v0, v0, Lio/sentry/instrumentation/file/d;->a:Ljava/io/FileInputStream;

    iget-object v2, p0, Lio/sentry/instrumentation/file/c;->b:[B

    iget v3, p0, Lio/sentry/instrumentation/file/c;->c:I

    invoke-virtual {v0, v2, v3, v1}, Ljava/io/FileInputStream;->read([BII)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
